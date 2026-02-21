
package com.parking.dao;

import com.parking.data.Conexion;
import com.parking.model.Rol;
import com.parking.model.Usuario;
import com.parking.util.PasswordUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class UsuarioDAO {
    
    public Usuario login(String username, String password){
        String sql = """
                     SELECT id, username, password, rol
                     FROM usuarios
                     WHERE username = ? AND estado = true
                     """;
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, username);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String passwordDB = rs.getString("password");
                if (!PasswordUtil.hash(password).equals(passwordDB)) {
                    return null;
                }
                
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRol(Rol.valueOf(rs.getString("rol")));
                
                return u;
                
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    
    }
    
    public boolean actualizar(Usuario u){
        
        String sql = """
                     UPDATE usuarios
                     SET password = ?, rol = ?
                     WHERE id = ?
                     """;
        
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, u.getPassword());
            ps.setString(2, u.getRol().name());
            ps.setInt(3, u.getId());
            
            return ps.executeUpdate() > 0;
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return false;
        
    }
    
    public boolean crear(Usuario u){
        
        String sql = """
                     INSERT INTO usuarios (username, password, rol)
                     VALUES (?, ?, ?)
                     """;
        
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getRol().name());
            
            return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<Usuario> listar(){
        
        List<Usuario> lista = new ArrayList<>();
        
        
        String sql = " SELECT id, username, rol FROM usuarios";
        
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            
            while(rs.next()){
                
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setRol(Rol.valueOf(rs.getString("rol")));
                
                lista.add(u);
                
            }
           
        } catch (Exception e) {
            e.printStackTrace();
        }
            
        return lista;
    }
    
    public boolean eliminar(int id){
        String sql = """
                     DELETE FROM usuarios WHERE id = ?
                     """;
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setInt(1, id);
            ps.executeUpdate();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    
    public boolean actualizarUsuario(Usuario u){
        String sql = """
                     UPDATE usuarios SET username = ?, password = ? , rol = ?
                     WHERE id = ?
                     """;
        
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getRol().name());
            ps.setInt(4, u.getId());
            
            return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    
    
}