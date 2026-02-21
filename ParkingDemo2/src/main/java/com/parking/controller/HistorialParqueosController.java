
package com.parking.controller;

import com.parking.dao.HistorialDAO;
import com.parking.model.Historial;
import com.parking.service.HistorialService;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class HistorialParqueosController{
    
    @FXML private TableView<Historial> tablaHistorial;
    @FXML private TableColumn<Historial, String> colPlaca;
    @FXML private TableColumn<Historial, String> colTipo;
    @FXML private TableColumn<Historial, String> colHoraIngreso;
    @FXML private TableColumn<Historial, String> colHoraSalida;
    @FXML private TableColumn<Historial, Double> colTotalPagar;
    @FXML private TextField txtFiltrar;
    @FXML private Label lblMensaje;
    
    private final ObservableList<Historial> lista = FXCollections.observableArrayList();
    
    
    private HistorialDAO historialDAO = new HistorialDAO();
    private HistorialService historialService = new HistorialService();
    
    
    @FXML
    private void initialize(){
        colPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        
        colHoraIngreso.setCellValueFactory(cellData -> 
                javafx.beans.binding.Bindings.createStringBinding(() ->
                        cellData.getValue().getHoraIngreso()
                        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                )
        );
        
        
        colHoraSalida.setCellValueFactory(cellData -> 
                javafx.beans.binding.Bindings.createStringBinding(() -> 
                        cellData.getValue().getHoraSalida()
                        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                )
        
        );
        
        colTotalPagar.setCellValueFactory(new PropertyValueFactory<>("totalPagar"));
        
        tablaHistorial.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        
        
        
        cargarDatosHistorial();
        
    }
    
    
    private void cargarDatosHistorial(){
        
        ObservableList<Historial> datos =
                FXCollections.observableArrayList(
                        historialService.listarHistorial()
                        
                );
        
        tablaHistorial.setItems(datos);
    }
    
    @FXML
    private void filtrarHistorialPorPlaca(){
        String placa = txtFiltrar.getText().trim();
        
        if (placa.isEmpty()) {
            lblMensaje.setText("");
            cargarDatosHistorial();
            return;
        }
        
        List<Historial> lista = historialService.listarHistorialPorPlaca(placa);
        if (lista.isEmpty()) {
            lblMensaje.setText("No se encontraron historial con esa placa");
            txtFiltrar.clear();
            txtFiltrar.requestFocus();
        }
        
        tablaHistorial.setItems(FXCollections.observableArrayList(lista));
        
    }
}
