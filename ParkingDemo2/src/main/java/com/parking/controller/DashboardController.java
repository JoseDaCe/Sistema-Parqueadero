
package com.parking.controller;

import com.parking.data.Session;
import com.parking.model.Rol;
import com.parking.model.Usuario;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class DashboardController {

    @FXML
    private StackPane contentArea;
    @FXML
    private BorderPane root;
    @FXML
    private MenuItem menuAdminUsuarios;
    @FXML
    private Menu menuUsuarioSesion;
    
    
    public void initialize(){
        
        Usuario user = Session.getUsuarioActual();
        
        if (user.getRol() != Rol.ADMIN ) {
            menuAdminUsuarios.setVisible(false);
            //
        }
        
        if (user != null) {
            menuUsuarioSesion.setText("👤 Bienvenido " + user.getUsername() + " (" + user.getRol() + ")" );
           // lblUsuarioSesion.setAlignment(Pos.TOP_RIGHT);
        }
        
        if (user == null) {
            logout();
            return;
        }
    
    }
   
    @FXML
    private void logout() {
        
        Session.cerrar();
    
        try {
            
            Parent view = FXMLLoader.load(getClass().getResource("/com/parking/forms/login.fxml"));
            
            
            Stage stage = (Stage) root.getScene().getWindow();
            stage.setScene(new Scene(view));
            
            stage.setMaximized(false);
            
            stage.setWidth(360);
            stage.setHeight(470);
            stage.setResizable(false);
            stage.centerOnScreen();
            
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
       
       
    }

    @FXML
    private void openIngreso() {
        try {
            javafx.fxml.FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/parking/forms/registro_parqueo.fxml")
            );
            Parent view = loader.load();
            contentArea.getChildren().setAll(view);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openSalida() {
        try {
            javafx.fxml.FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/parking/forms/vehiculos_activos.fxml"));
            Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @FXML
    private void showHome() {
        contentArea.getChildren().setAll(
                new Label("Bienvenido al sistema de parking"));
    }
    
    @FXML
    private void openReporteDiario(){
        try {
            javafx.fxml.FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/parking/forms/reportes.fxml"));
            Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
                    
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void openReporteMensual(){
         try {
            javafx.fxml.FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/parking/forms/reporte_mensual.fxml"));
            Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
                    
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    @FXML
    private void openConfigUsuario(){
        try {
            javafx.fxml.FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/parking/forms/config_usuario.fxml"));
            Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void openAdminUsuarios(){
        try {
            javafx.fxml.FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/parking/forms/admin_usuarios.fxml"));
            Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void openVehiculos(){
        try {
            javafx.fxml.FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/parking/forms/vehiculos.fxml"));
            Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void openHistorial(){
        try {
            javafx.fxml.FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/parking/forms/historial-parqueos.fxml"));
            Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
}
