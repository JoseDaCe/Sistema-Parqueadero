
package com.parking.service;

import com.parking.dao.ParqueoDAO;
import com.parking.dao.VehiculoDAO;
import com.parking.model.Vehiculo;
import java.util.List;


public class VehiculoService {
    
    private VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private ParqueoDAO  parqueoDAO = new ParqueoDAO();
    
    public List<Vehiculo> listar(){
        return vehiculoDAO.listar();
    }
    
    public List<Vehiculo> buscar(String placa){
        return parqueoDAO.buscarPorPlaca(placa);
    }
    
    /*
    public boolean eliminar(int id){
        return vehiculoDAO.eliminarVehiculo(id);
    }*/
    
    
    
}
