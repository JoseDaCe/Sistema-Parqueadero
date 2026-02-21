
package com.parking.controller;


import com.parking.data.Session;
import com.parking.model.Rol;
import com.parking.model.Usuario;
import com.parking.service.UsuarioService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {
    
    @FXML private TextField txtUser;
    @FXML private PasswordField txtPass;
    @FXML private Label lblMensaje;
    
    private UsuarioService usuarioService = new UsuarioService();
   
    
    @FXML
    private void login(){
        String user = txtUser.getText();
        String pass = txtPass.getText();
        
        if (user.isEmpty() || pass.isEmpty()) {
            lblMensaje.setText("⚠ Complete todos los campos");
            return;
        }
        
      Usuario u = usuarioService.login(user, pass);
      
        if (u == null) {
            lblMensaje.setText("Usuario o contraseña Incorrectos");
            return;
        }
        
        //guardar sesion
        
        Session.setUsuarioActual(u);
        
        
        try {
            Stage stage = (Stage) txtUser.getScene().getWindow();
            
            
            if (u.getRol() == Rol.ADMIN) {
                abrirDashboard();
            }else{
                abrirDashboardOperador();
            }
          
            stage.setResizable(false);
            
            cerrarLogin();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    
    
    private void abrirDashboard(){
        try {
              FXMLLoader loader = new FXMLLoader(
                LoginController.class.getResource("/com/parking/forms/dashboard.fxml")
        );
            
            javafx.scene.Scene scene = new Scene(loader.load());
            
            javafx.stage.Stage stage = new javafx.stage.Stage();
            
            stage.setTitle("Dashboar - Parqueadero");
            stage.setScene(scene);
            stage.show();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void abrirDashboardOperador(){
        try {
            FXMLLoader loader = new FXMLLoader(
            LoginController.class.getResource("/com/parking/forms/dashboard_operador.fxml")
            );
            
            javafx.scene.Scene scene = new Scene(loader.load());
            
            javafx.stage.Stage stage = new Stage();
            stage.setTitle("Dshboard - Parqueadero");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void cerrarLogin(){
        
        Stage stage = (Stage) txtUser.getScene().getWindow();
        stage.close();
        
    }
    
    
    
}
