
package com.parking.controller;

import com.parking.dao.ParqueoDAO;
import com.parking.dao.VehiculoDAO;
import com.parking.model.VehiculoActivo;
import com.parking.service.CobroService;
import com.parking.util.PdfReporteUtil;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;
import javafx.util.Duration;

public class RegistroParqueoController {

@FXML
private TextField txtPlaca;

@FXML
private ComboBox<String> cmbTipo;

@FXML
private TextField txtHora;

@FXML
private Label lblMensaje;

@FXML private TableView<VehiculoActivo> tablaVehiculos;

@FXML private Button btnRegistrar;

@FXML private StackPane rootStack;

@FXML
private void initialize(){
    cmbTipo.getItems().addAll("Carro", "Moto");
    
    //para mayuscula
    txtPlaca.textProperty().addListener((obs, old, val) -> {
        txtPlaca.setText(val.toUpperCase());
    });

    
    DateTimeFormatter formatter = 
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    txtHora.setText(LocalDateTime.now().format(formatter));
}


@FXML
private void registrarIngreso(){
    
    String placa = txtPlaca.getText();
    String tipo = cmbTipo.getValue();
    
    if (placa.isEmpty() || tipo == null) {
        lblMensaje.setText("Complete todos los campos");
        txtPlaca.requestFocus();
        
       
        /*lblMensaje.getStyleClass().removeAll("lbl-success");
        lblMensaje.getStyleClass().add("lbl-error");*/
        return;
    }
    
    VehiculoDAO vehiculoDAO = new VehiculoDAO();
    ParqueoDAO parqueoDAO = new ParqueoDAO();
    
    Integer vehiculoId = vehiculoDAO.obtenerIdPorPlaca(placa);
    
    
    if (vehiculoId == null) {
        vehiculoId = vehiculoDAO.insertarVehiculo(placa, tipo, null, null);
    }
    
     if (parqueoDAO.existeVehiculoActivo(vehiculoId)) {
        lblMensaje.setText("El vehiculo ya esta dentro del parqueadero");
        limpiarFormulario();
        return;
    }
    
    /*if (parqueoDAO.existeActivo(vehiculoId)) {
        lblMensaje.setText("El vehiculo ya esta dentro del parqueadero");
    }*/
    
    parqueoDAO.registrarIngreso(vehiculoId);
    lblMensaje.setText("");
    mostrarToast("Vehiculo ingresado correctamente");
    //lblMensaje.setText("Ingreso registrado correctamente");
    lblMensaje.getStyleClass().removeAll("lbl-error");
    lblMensaje.getStyleClass().add("lbl-success");
    
    FileChooser fc = new FileChooser();
   
    fc.setInitialFileName("ticket_" + placa + ".pdf");
    fc.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("PDF", "*.pdf"));
    
    File file = fc.showSaveDialog(btnRegistrar.getScene().getWindow());
    
    if (file != null) {
        PdfReporteUtil.generarReciboTermicoIngreso("PARQUEADERO JOS",placa, tipo, LocalDateTime.now(), file);
    }
    
     limpiarFormulario();
     
}

private void limpiarFormulario() {
    txtPlaca.clear();
    cmbTipo.getSelectionModel().clearSelection();
    txtPlaca.requestFocus();
}


private void registrarSalida(VehiculoActivo vehiculo){
    
    LocalDateTime salida = LocalDateTime.now();
    
    double total = CobroService.calcularTotal(
            vehiculo.getHoraIngreso(),
            salida,
            vehiculo.getTipo()
    );
    
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
    alert.setTitle("Confirmar Salida");
    alert.setHeaderText("Salida del vehiculo " + vehiculo.getPlaca());
    alert.setContentText(
            "Hora ingreso: " + vehiculo.getHoraIngreso() +
            "\nHora salida: " + salida +
            "\n\nTotal a pagar: $" + total        
    );
    
    alert.showAndWait().ifPresent(res -> {
        if (res == ButtonType.OK) {
            
            ParqueoDAO dao = new ParqueoDAO();
            dao.registrarSalida(vehiculo.getId(), total);
            
            tablaVehiculos.getItems().remove(vehiculo);
        }
    });
    
}

public void mostrarToast(String mensaje){
    
    Label toast = new Label(mensaje);
    toast.setStyle("""
                   -fx-background-color: #006B72;
                    -fx-text-fill: white;
                    -fx-padding: 10 20;
                    -fx-background-radius: 20;
                   """);
    
    
    rootStack.getChildren().add(toast);
    
    StackPane.setAlignment(toast, Pos.BOTTOM_CENTER);
    StackPane.setMargin(toast, new Insets(0,0,30,0));
    
    FadeTransition fadeIn = new FadeTransition(Duration.millis(200), toast);
    fadeIn.setFromValue(0);
    fadeIn.setToValue(1);
    
    
    PauseTransition stay = new PauseTransition(Duration.seconds(2));
    
    FadeTransition fadeOut = new FadeTransition(Duration.millis(300), toast);
    fadeOut.setFromValue(1);
    fadeOut.setToValue(0);
    fadeOut.setOnFinished(e -> rootStack.getChildren().remove(toast));
    
    new SequentialTransition(fadeIn, stay, fadeOut).play();
    

}
  
}
