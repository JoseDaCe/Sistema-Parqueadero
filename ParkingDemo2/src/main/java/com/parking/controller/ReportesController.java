
package com.parking.controller;

import com.parking.dao.ReporteDAO;
import com.parking.model.Reporte;
import com.parking.util.PdfReporteUtil;
import java.io.File;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;


public class ReportesController {
    @FXML private DatePicker dpFecha;
    @FXML private Label lblVehiculos;
    @FXML private Label lblCarros;
    @FXML private Label lblMotos;
    @FXML private Label lblTotal;
    
    private final ReporteDAO dao = new ReporteDAO();
    
    @FXML
    private void initialize() {
        lblVehiculos.setText("0");
        lblCarros.setText("0");
        lblMotos.setText("0");
        lblTotal.setText("$0");
    }

    
    @FXML
    private void generarReporte(){
        
        if (dpFecha.getValue() == null) {
            mostrarError("Seleccione una fecha");
            return;
        }
        
        Reporte r = dao.reporteDiario(dpFecha.getValue());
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
    private void exportarPDF(){
        if (dpFecha.getValue() == null) {
            mostrarError("Primero genere el reporte");
            return;
        }
        
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Guardar reporte PDF");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Archivos PDF", "*.pdf"));
        
        fileChooser.setInitialFileName(
                "reporte_diario_" + dpFecha.getValue() + ".pdf");
        
        File file = fileChooser.showSaveDialog(
                dpFecha.getScene().getWindow());
     
        
        if (file == null) return;
       
        Reporte r = dao.reporteDiario(dpFecha.getValue());
        
        PdfReporteUtil.generarReporteDiario(r, dpFecha.getValue(), file);
        
        mostrarInfo("PDF generado correctamente");
        
    }
    
    private void mostrarInfo(String mensaje){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Informacion");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
   
}
