
package com.parking.dao;

import com.parking.data.Conexion;
import com.parking.model.Vehiculo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class VehiculoDAO {
    
    public Integer obtenerIdPorPlaca(String placa){
        
        String sql = "SELECT id FROM vehiculos WHERE placa = ?";
        try (Connection con = Conexion.getConexion(); 
             PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setString(1, placa);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("id");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    
    public int insertarVehiculo(String placa, String tipo, String marca, String color){
        
        String sql = """
                     INSERT INTO vehiculos (placa, tipo, marca, color)
                     VALUES (?, ?, ?, ?)
                     """;
        
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(
                sql, PreparedStatement.RETURN_GENERATED_KEYS)){
            
            ps.setString(1, placa);
            ps.setString(2, tipo);
            ps.setString(3, marca);
            ps.setString(4, color);
            
            ps.executeUpdate();
            
            ResultSet rs = ps.getGeneratedKeys();
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        throw new RuntimeException("No se pudo Ingresar el vehiculo");
    }
    
    public List<Vehiculo> listar(){
        
        List<Vehiculo> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM vehiculos";
        
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                
                lista.add(new Vehiculo(
                rs.getInt("id"),
                rs.getString("placa"),
                rs.getString("tipo")
                ));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    /*
    public boolean eliminarVehiculo(int id){
        
        String sql = "DELETE FROM vehiculos WHERE id = ?";
        
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }*/
    
    
    
}


