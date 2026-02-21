package com.parking.controller;


import com.parking.model.Vehiculo;
import com.parking.service.VehiculoService;
import java.util.List;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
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

public class VehiculosController {
    
    @FXML private TableView<Vehiculo> tablaVehi;
    @FXML private TableColumn<Vehiculo, Integer> colId;
    @FXML private TableColumn<Vehiculo, String> colPlaca;
    @FXML private TableColumn<Vehiculo, String> colTipo;
    @FXML private TableColumn<Vehiculo, Void> colAccion;
    @FXML private TextField txtPlaca;
    @FXML private Label lblMensaje;
    
    
    private VehiculoService vehiculoService= new VehiculoService();
    private ObservableList<Vehiculo> lista = FXCollections.observableArrayList();
    
    @FXML
    public void initialize(){
        
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        
        tablaVehi.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        
        
        cargarVehiculos();
        botonesAccion();
        
    }
    
    
    public void cargarVehiculos(){
        lista.setAll(vehiculoService.listar());
        tablaVehi.setItems(lista);
    }
    
    private void botonesAccion(){
        colAccion.setCellFactory(param -> new TableCell<Vehiculo, Void>(){
            private final Button btnEditar = new Button("Editar");
            //private final Button btnEliminar = new Button("Eliminar");
            private final HBox contanedor = new HBox(10, btnEditar);
            
            {
                btnEditar.getStyleClass().add("btn-orange");
               // btnEliminar.getStyleClass().add("btn-danger");
                
                btnEditar.setOnAction(e -> {
                    Vehiculo vehiculo = getTableView().getItems().get(getIndex());
                    //editar usuario
                });
                
                /*
                btnEliminar.setOnAction(e ->{
                    Vehiculo vehiculo = getTableView().getItems().get(getIndex());
                    eliminarUsuario(vehiculo);
                });
                */
                
                contanedor.setAlignment(Pos.CENTER);
            }
            
            @Override
            protected void updateItem(Void item, boolean empty){
                
                super.updateItem(item, empty);
                setGraphic(empty ? null : contanedor);
            }
            
        });
    }
    
    @FXML
    private void buscarVehiculo(){
        String placa = txtPlaca.getText().trim();
        
        if (placa.isEmpty()) {
            lblMensaje.setText("");
            cargarVehiculos();
            return;
        }
        
        List<Vehiculo> lista = vehiculoService.buscar(placa);
        if (lista.isEmpty()) {
            lblMensaje.setText("No se encontro vehiculo con esa placa");
            txtPlaca.clear();
            txtPlaca.requestFocus();
        }
        
        tablaVehi.setItems(FXCollections.observableArrayList(lista));
    }
    
    /*
    @FXML
    private void eliminarVehiculo(Vehiculo v){
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar Eliminacion");
        alert.setHeaderText(null);
        alert.setContentText("Desea eliminar el vehiculo: " + v.getPlaca() + " ?" );
        
        Optional<ButtonType> result = alert.showAndWait();
        
        if (result.isPresent() && result.get() == ButtonType.OK) {
            
            vehiculoService.eliminar(v.getId());
            cargarVehiculos();
            mostrarExito("Vehiculo Eliminado con exito");
            
        }
        
    }*/
    
    
    
    private void mostrarExito(String mensaje){
        lblMensaje.setStyle("-fx-text-fill: green;");
        lblMensaje.setText(mensaje);
    }
    
    private void  mostrarError(String mensaje){
        lblMensaje.setStyle("-fx-text-fill: red;");
        lblMensaje.setText(mensaje);
    }

  
    
}
