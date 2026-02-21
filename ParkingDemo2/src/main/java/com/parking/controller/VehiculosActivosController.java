
package com.parking.controller;

import com.parking.dao.ParqueoDAO;
import com.parking.model.VehiculoActivo;
import com.parking.service.CobroService;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;


public class VehiculosActivosController {
    
    @FXML private TableView<VehiculoActivo> tablaVehiculos;
    @FXML private TableColumn<VehiculoActivo, String> colPlaca;
    @FXML private TableColumn<VehiculoActivo, String> colTipo;
    @FXML private TableColumn<VehiculoActivo, String> colHoraIngreso;
    @FXML private TableColumn<VehiculoActivo, Void> colAccion;
    @FXML private TextField txtPlaca;
    @FXML private Label lblMensaje;
    private final ObservableList<VehiculoActivo> lista = FXCollections.observableArrayList();
    
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    private ParqueoDAO parqueoDAO = new ParqueoDAO();
    
    @FXML
    private void initialize(){
        colPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        
        tablaVehiculos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        colPlaca.setMinWidth(120);
        colTipo.setMinWidth(120);
        colHoraIngreso.setMinWidth(200);
        colAccion.setMinWidth(120);
        
        colHoraIngreso.setCellValueFactory(cellData ->
                javafx.beans.binding.Bindings.createStringBinding(() ->
                    cellData.getValue().getHoraIngreso()
                             .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
        );
        
        agregarBotonSalida();
        CargarDatos();
        
    }
    
    private void CargarDatos(){
        
        
      ObservableList<VehiculoActivo> datos =
              FXCollections.observableArrayList(
                  parqueoDAO.obtenerVehiculosActivos()
              );
                
        
        tablaVehiculos.setItems(datos);
    }
    
    
    @FXML
    private void buscarVehiculo(){
        
        String placa = txtPlaca.getText().trim();
        
        if (placa.isEmpty()) {
            lblMensaje.setText("");
            CargarDatos();
            return;
        }
        
        List<VehiculoActivo> lista = parqueoDAO.buscarActivosPorPlaca(placa);
        
        if (lista.isEmpty()) {
           lblMensaje.setText("No se encontro vehiculos con esa placa");
           txtPlaca.clear();
           txtPlaca.requestFocus();
        }
        
        tablaVehiculos.setItems(FXCollections.observableArrayList(lista));
        
    }
    
    
    private void agregarBotonSalida(){
        colAccion.setCellFactory(param -> new TableCell<>(){
            
            private final Button btnSalida = new Button("Salida");
            
            
            {
                btnSalida.getStyleClass().add("btn-danger");
                btnSalida.setOnAction(e -> {
                    VehiculoActivo vehiculo = getTableView().getItems().get(getIndex());
                    registrarSalida(vehiculo);
                });
                
            }
            
            @Override
            protected void updateItem(Void item, boolean empty){
                super.updateItem(item, empty);
                setGraphic(empty ? null : btnSalida);
            }
            
        });         
    }
    
     
    
    private void registrarSalida(VehiculoActivo vehiculo){
        System.out.println("Salida de: " + vehiculo.getPlaca());
        
        LocalDateTime salida = LocalDateTime.now();
        
        vehiculo.getHoraIngreso().format(FORMATTER);
        salida.format(FORMATTER);
        
        double total = CobroService.calcularTotal(vehiculo.getHoraIngreso(), salida, vehiculo.getTipo());
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar salida");
        alert.setHeaderText("Salida del vehiculo " + vehiculo.getPlaca());
        alert.setContentText(
              "Hora ingreso: " + vehiculo.getHoraIngreso() +
              "\nHora salida: " + salida + 
              "\n\nTotal a pagar: $" + total);
        
        alert.showAndWait().ifPresent(res -> {
            if (res == ButtonType.OK) {
                ParqueoDAO dao = new ParqueoDAO();
                dao.registrarSalida(vehiculo.getId(), total);
                CargarDatos();
                
            }
        });
        
    }
    
    
    
    
    
   
    
    
    
}
