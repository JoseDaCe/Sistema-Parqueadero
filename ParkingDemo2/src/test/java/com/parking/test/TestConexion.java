
package com.parking.test;

import com.parking.data.Conexion;

public class TestConexion {
    
    public static void main(String[] args) {
        try {
            Conexion.getConexion();
            System.out.println("Conectado a la BD");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
}
