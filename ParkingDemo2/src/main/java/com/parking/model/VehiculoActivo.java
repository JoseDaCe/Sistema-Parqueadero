
package com.parking.model;

import java.time.LocalDateTime;


public class VehiculoActivo {
    private int id;
    private String placa;
    private String tipo;
    private LocalDateTime horaIngreso;

    public VehiculoActivo(int id, String placa, String tipo, LocalDateTime horaIngreso) {
        this.id = id;
        this.placa = placa;
        this.tipo = tipo;
        this.horaIngreso = horaIngreso;
    }

    public int getId() {
        return id;
    }

    public String getPlaca() {
        return placa;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDateTime getHoraIngreso() {
        return horaIngreso;
    }
    
    
    
    
}
