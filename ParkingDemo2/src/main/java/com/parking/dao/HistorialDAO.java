
package com.parking.dao;

import com.parking.data.Conexion;
import com.parking.model.Historial;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;


public class HistorialDAO {
    
    
    public List<Historial> historialParqueo(){
        List<Historial> lista = new ArrayList<>();
        
        String sql = """
                     SELECT
                        p.id,
                        v.placa,
                        v.tipo,
                        p.hora_ingreso,
                        p.hora_salida,
                        p.total_pagar
                     FROM registro_parqueo p
                     JOIN vehiculos v ON p.vehiculo_id = v.id
                     WHERE p.estado = 'FINALIZADO'
                     ORDER BY p.hora_ingreso ASC
                     """;
        
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                
                Timestamp ts = rs.getTimestamp("hora_ingreso");
                Timestamp tsa = rs.getTimestamp("hora_salida");
                
                LocalDateTime horaIngreso = ts
                        .toInstant()
                        .atZone(ZoneId.of("America/Bogota"))
                        .toLocalDateTime();
                
                LocalDateTime horaSalida = tsa
                        .toInstant()
                        .atZone(ZoneId.of("America/Bogota"))
                        .toLocalDateTime();
                
                
                lista.add(new Historial(
                        rs.getInt("id"),
                        rs.getString("placa"),
                        rs.getString("tipo"),
                        horaIngreso,
                        horaSalida,
                        rs.getDouble("total_pagar")
                
                ));
                
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        
        return lista;
    }
    
    public List<Historial> historialPorPlaca(String placa){
      List<Historial> lista = new ArrayList<>();
      
      String sql = """
                   SELECT
                        p.id,
                        v.placa,
                        v.tipo,
                        p.hora_ingreso,
                        p.hora_salida,
                        p.total_pagar
                     FROM registro_parqueo p
                     JOIN vehiculos v ON p.vehiculo_id = v.id
                     WHERE p.estado = 'FINALIZADO'
                     AND v.placa=?
                   """;
      
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, placa );
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Timestamp ts = rs.getTimestamp("hora_ingreso");
                Timestamp tsa = rs.getTimestamp("hora_salida");
                
                LocalDateTime horaIngreso = ts
                        .toInstant()
                        .atZone(ZoneId.of("America/Bogota"))
                        .toLocalDateTime();
                
                LocalDateTime horaSalida = tsa
                        .toInstant()
                        .atZone(ZoneId.of("America/Bogota"))
                        .toLocalDateTime();
                
                lista.add(new Historial(
                        rs.getInt("id"),
                        rs.getString("placa"),
                        rs.getString("tipo"),
                        horaIngreso,
                        horaSalida,
                        rs.getDouble("total_pagar")
                ));
                
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
      
      return lista;  
    }
    
    
}
