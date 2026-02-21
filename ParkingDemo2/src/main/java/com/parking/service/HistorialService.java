
package com.parking.service;

import com.parking.dao.HistorialDAO;
import com.parking.model.Historial;
import java.util.List;


public class HistorialService {
    
    private HistorialDAO historialDAO = new HistorialDAO();
    
    public List<Historial> listarHistorial(){
        return historialDAO.historialParqueo();
        
    }
    
    public List<Historial> listarHistorialPorPlaca(String placa){
        return historialDAO.historialPorPlaca(placa);
    }
    
    
}


