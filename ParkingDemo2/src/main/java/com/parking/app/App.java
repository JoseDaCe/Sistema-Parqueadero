package com.parking.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {
    
    @Override
    public void start(Stage stage) throws Exception{
        Scene scene = new Scene(
                FXMLLoader.load(getClass().getResource("/com/parking/forms/login.fxml")),
                350,430
        );
        
        stage.setTitle("Sistema de Parqueadero");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
        
    }

 
    public static void main(String[] args) {
        launch();
    }

}