
package com.parking.model;

import java.time.LocalDateTime;


public class Historial {
    private int id;
    private String placa;
    private String tipo;
    private LocalDateTime horaIngreso;
    private LocalDateTime horaSalida;
    private double totalPagar;

    public Historial(int id, String placa, String tipo, LocalDateTime horaIngreso, LocalDateTime horaSalida, double totalPagar) {
        this.id = id;
        this.placa = placa;
        this.tipo = tipo;
        this.horaIngreso = horaIngreso;
        this.horaSalida = horaSalida;
        this.totalPagar = totalPagar;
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

    public LocalDateTime getHoraSalida() {
        return horaSalida;
    }

    public double getTotalPagar() {
        return totalPagar;
    }
    
    
    
    
    
}
