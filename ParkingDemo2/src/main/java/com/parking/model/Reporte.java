
package com.parking.model;


public class Reporte {
    
    private int totalVehiculos;
    private int totalCarros;
    private int totalMotos;
    private double totalRecaudo;

    public Reporte(int totalVehiculos, int totalCarros, int totalMotos, double totalRecaudo) {
        this.totalVehiculos = totalVehiculos;
        this.totalCarros = totalCarros;
        this.totalMotos = totalMotos;
        this.totalRecaudo = totalRecaudo;
    }

    public int getTotalVehiculos() {
        return totalVehiculos;
    }

    public int getTotalCarros() {
        return totalCarros;
    }

    public int getTotalMotos() {
        return totalMotos;
    }

    public double getTotalRecaudo() {
        return totalRecaudo;
    }
    
    
    
    
    
}
