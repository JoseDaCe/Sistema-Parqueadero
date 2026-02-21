
package com.parking.dao;

import com.parking.data.Conexion;
import com.parking.model.Reporte;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;


public class ReporteDAO {
    
    public Reporte reporteDiario(LocalDate fecha){
        
        String sql = """
                     SELECT
                        COUNT(*) AS total_vehiculos,
                        SUM(CASE WHEN v.tipo = 'Carro' THEN 1 ELSE 0 END) AS carros,
                        SUM(CASE WHEN v.tipo = 'Moto' THEN 1 ELSE 0 END) AS motos,
                        COALESCE(SUM(p.total_pagar),0) AS total
                     FROM registro_parqueo p
                     JOIN vehiculos v ON p.vehiculo_id = v.id
                     WHERE DATE(p.hora_salida) = ?
                     AND p.estado = 'FINALIZADO'
                     """;
        
        try (Connection con = Conexion.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setDate(1, java.sql.Date.valueOf(fecha));
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return new Reporte(
                    rs.getInt("total_vehiculos"),
                    rs.getInt("carros"),
                    rs.getInt("motos"),
                    rs.getDouble("total")
                );
            }
           
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Reporte(0, 0, 0, 0);
    }
    
    public Reporte reporteMensual(int mes, int anio){
        
        String sql = """
                     SELECT 
                        COUNT(*) AS total_vehiculos,
                        SUM(CASE WHEN v.tipo = 'Carro' THEN 1 ELSE 0 END) AS carros,
                        SUM(CASE WHEN v.tipo = 'Moto' THEN 1 ELSE 0 END) AS motos,
                        COALESCE(SUM(p.total_pagar),0) AS total
                    FROM registro_parqueo p
                    JOIN vehiculos v ON p.vehiculo_id = v.id
                    WHERE MONTH(p.hora_salida) = ?
                    AND YEAR(p.hora_salida) = ?
                    AND p.estado = 'FINALIZADO'
                     """;
        
        try(Connection con = Conexion.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, mes);
            ps.setInt(2, anio);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return new Reporte(
                    rs.getInt("total_vehiculos"),
                    rs.getInt("carros"),
                    rs.getInt("motos"),
                    rs.getDouble("total"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Reporte(0, 0, 0, 0);
    }
    
    
}
