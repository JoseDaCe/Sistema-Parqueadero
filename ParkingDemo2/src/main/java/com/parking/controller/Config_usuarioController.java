
package com.parking.controller;

import com.parking.data.Session;
import com.parking.model.Usuario;
import com.parking.service.UsuarioService;
import com.parking.util.PasswordUtil;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;


public class Config_usuarioController {
    
    @FXML private PasswordField txtActual, txtNueva, txtConfirmar;
    @FXML private Label lblmensaje;
    @FXML private StackPane rootStack;
    
    private UsuarioService usuarioService =new UsuarioService();
    
    @FXML
    private void cambiarPassword(){
        
        Usuario u = Session.getUsuarioActual();
        
        if (txtActual.getText().isEmpty()) {
            mostrarToastError("Complete los datos");
            return;
            
        }else{
            if (!PasswordUtil.hash(txtActual.getText()).equals(u.getPassword())) {
                mostrarToastError("Contraseña actual incorrecta");
                return;
            }
        }
        
        
        if (txtNueva.getText().isEmpty() || txtConfirmar.getText().isEmpty()) {
            mostrarToastError("Complete los datos");
            return;
        }else{
            if (!txtNueva.getText().equals(txtConfirmar.getText())) {
                mostrarToastError("Las contraseñas no coinciden");
                return;
            }
        }
        
        
        u.setPassword(PasswordUtil.hash(txtNueva.getText()));
        usuarioService.actualizar(u);
        
        mostrarToastExito("Contraseña actualizada");
        limpiarFormulario();
 
        
    }
    
    public void mostrarToastError(String mensaje){
        
        Label toast = new Label(mensaje);
        
        toast.setStyle("""
                   -fx-background-color: #E53935;
                    -fx-text-fill: white;
                    -fx-padding: 10 20;
                    -fx-background-radius: 20;
                   """);
        
        rootStack.getChildren().add(toast);
        
        StackPane.setAlignment(toast, Pos.BOTTOM_CENTER);
        StackPane.setMargin(toast, new Insets(0, 0, 30, 0));
        
        FadeTransition fadeIn = new FadeTransition(Duration.millis(300), toast);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        
        PauseTransition stay = new PauseTransition(Duration.seconds(2));
    
        FadeTransition fadeOut = new FadeTransition(Duration.millis(400), toast);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);
        fadeOut.setOnFinished(e -> rootStack.getChildren().remove(toast));

        new SequentialTransition(fadeIn, stay, fadeOut).play();
         
    }
    
    public void mostrarToastExito(String mensaje){
        
        Label toast = new Label(mensaje);
        
        toast.setStyle("""
                   -fx-background-color: #006B72;
                    -fx-text-fill: white;
                    -fx-padding: 10 20;
                    -fx-background-radius: 20;
                   """);
        
        rootStack.getChildren().add(toast);
        
        StackPane.setAlignment(toast, Pos.BOTTOM_CENTER);
        StackPane.setMargin(toast, new Insets(0, 0, 30, 0));
        
        FadeTransition fadeIn = new FadeTransition(Duration.millis(300), toast);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        
        PauseTransition stay = new PauseTransition(Duration.seconds(2));
    
        FadeTransition fadeOut = new FadeTransition(Duration.millis(400), toast);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);
        fadeOut.setOnFinished(e -> rootStack.getChildren().remove(toast));

        new SequentialTransition(fadeIn, stay, fadeOut).play();
         
    }
    
    private void limpiarFormulario(){
        txtActual.clear();
        txtNueva.clear();
        txtConfirmar.clear();
        txtActual.requestFocus();
    }
    
    
    

      
    
}
