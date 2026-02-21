
package com.parking.service;

import java.time.Duration;
import java.time.LocalDateTime;


public class CobroService {
    
    public static double calcularTotal(
            LocalDateTime ingreso,
            LocalDateTime salida,
            String tipoVehiculo){
        
        long minutos = Duration.between(ingreso, salida).toMinutes();
        
        long horas = (minutos / 60);
        if (minutos % 60 !=0) {
            horas++;
        }
        
        double tarifa;
        
        switch (tipoVehiculo) {
            case "CARRO":
                tarifa = 3000;
                break;
            case "MOTO":
                tarifa = 1500;
                break;
            default:
                tarifa = 2000;
        }
        
        return horas * tarifa;
        
    }
    
}
