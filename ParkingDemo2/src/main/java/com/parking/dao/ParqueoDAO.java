
package com.parking.dao;

import com.parking.controller.VehiculosActivosController;
import com.parking.data.Conexion;
import com.parking.model.Vehiculo;
import com.parking.model.VehiculoActivo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;


public class ParqueoDAO {
    
    public void registrarSalida(int parqueoId, double totalPagar){
        String sql = " UPDATE registro_parqueo SET hora_salida = NOW(),total_pagar = ?, estado = 'FINALIZADO' WHERE id = ? " ;
        
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setDouble(1, totalPagar);
            ps.setInt(2, parqueoId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    public void registrarIngreso(int vehiculoId){
        
        String sql= """
                    INSERT INTO registro_parqueo (vehiculo_id, hora_ingreso, estado)
                    VALUES (?, NOW(), 'activo')
                    """;
        
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setInt(1, vehiculoId);
            ps.executeUpdate();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean existeVehiculoActivo(int vehiculoId){
        String sql = " SELECT COUNT(*) FROM registro_parqueo WHERE vehiculo_id = ? AND estado = 'ACTIVO'";
        
        
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, vehiculoId);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return false;
        
    }
    
    public List<VehiculoActivo> obtenerVehiculosActivos(){
        List<VehiculoActivo> lista = new ArrayList<>();
        
        String sql = """
                     SELECT
                        p.id,
                        v.placa,
                        v.tipo,
                        p.hora_ingreso
                     FROM registro_parqueo p
                     JOIN vehiculos v ON p.vehiculo_id = v.id
                     WHERE p.estado = 'ACTIVO'
                     ORDER BY p.hora_ingreso ASC
                     """;
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
            
            while (rs.next()) {
                
                Timestamp ts = rs.getTimestamp("hora_ingreso");
                
                LocalDateTime horaIngreso = ts
                        .toInstant()
                        .atZone(ZoneId.of("America/Bogota"))
                        .toLocalDateTime();
                
                lista.add(new VehiculoActivo(
                     rs.getInt("id"),
                     rs.getString("placa"),
                     rs.getString("tipo"),
                     horaIngreso
                ));
               

            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return lista;
    }
    
    
    public List<VehiculoActivo> buscarActivosPorPlaca(String placa){
        
        List<VehiculoActivo> lista = new ArrayList<>();
        
        String sql = """
                SELECT p.id, v.placa, v.tipo, p.hora_ingreso
                FROM registro_parqueo p
                JOIN vehiculos v ON p.vehiculo_id = v.id
                WHERE p.estado = 'ACTIVO'
                AND v.placa LIKE ?
                """;
        
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, "%" + placa + "%");
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                
                Timestamp ts = rs.getTimestamp("hora_ingreso");
                
                LocalDateTime horaIngreso = ts
                        .toInstant()
                        .atZone(ZoneId.of("America/Bogota"))
                        .toLocalDateTime();
                
                lista.add(new VehiculoActivo(
                     rs.getInt("id"),
                     rs.getString("placa"),
                     rs.getString("tipo"),
                     horaIngreso
                ));
                 
                
            }
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return lista;
    }
    
    
    public List<Vehiculo> buscarPorPlaca(String placa){
        List<Vehiculo> lista = new ArrayList<>();
        
        String sql = " SELECT * FROM vehiculos WHERE placa = ?  ";
        
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, placa );
            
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
    
    
    
    
}
