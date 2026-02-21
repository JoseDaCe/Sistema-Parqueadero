
package com.parking.controller;

import com.parking.dao.ReporteDAO;
import com.parking.model.Reporte;
import com.parking.util.PdfReporteUtil;
import java.io.File;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;


public class ReporteMensualController {
    @FXML private ComboBox<String> cmbMes;
    @FXML private ComboBox<Integer> cmbAnio;
    @FXML private Label lblVehiculos;
    @FXML private Label lblCarros;
    @FXML private Label lblMotos;
    @FXML private Label lblTotal;
    
    private final ReporteDAO dao = new ReporteDAO();
    
    @FXML
    private void initialize(){
        
        cmbMes.getItems().addAll(
            "Enero","Febrero","Marzo","Abril","Mayo","Junio",
            "Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre");
        
        int anioActual = java.time.Year.now().getValue();
        for (int i = anioActual - 5; i <= anioActual ; i++) {
           cmbAnio.getItems().add(i);
        }
        
        lblVehiculos.setText("0");
        lblCarros.setText("0");
        lblMotos.setText("0");
        lblTotal.setText("$0");
       
    }
    
    @FXML
    private void generarReporteMensual(){
        if (cmbMes.getValue() == null || cmbAnio.getValue() == null) {
            mostrarError("Seleccione mes y año");
            return;
        }
        
        int mes = cmbMes.getSelectionModel().getSelectedIndex() + 1;
        int anio = cmbAnio.getValue();
        
        Reporte r = dao.reporteMensual(mes, anio);
        
        lblVehiculos.setText(String.valueOf(r.getTotalVehiculos()));
        lblCarros.setText(String.valueOf(r.getTotalCarros()));
        lblMotos.setText(String.valueOf(r.getTotalMotos()));
        lblTotal.setText("$ " + r.getTotalRecaudo());
    }
    
    
      private void mostrarError(String mensaje) {
        
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
        
    }
      
    @FXML
    private void exportarPDFMensual(){
        
        if (cmbMes.getValue() == null || cmbAnio.getValue() == null) {
            mostrarError("Seleccione mes y año");
            return;
        }
        
        int mes = cmbMes.getSelectionModel().getSelectedIndex() + 1;
        int anio = cmbAnio.getValue();
        
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Guardar Reporte mensual");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("PDF", "*.pdf"));
        
        fileChooser.setInitialFileName(
                "reporte_mensual_" + mes + "_" + anio + ".pdf");
        
        File file = fileChooser.showSaveDialog(
                cmbMes.getScene().getWindow());
        
        if(file == null) return;
        
        Reporte r = dao.reporteMensual(mes, anio);
        
        PdfReporteUtil.generarReporteMensual(r, mes, anio, file);
        
        mostrarInfo("PDF mensual generado");
        
    }
    
    private void mostrarInfo(String mensaje){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Informacion");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    
}
