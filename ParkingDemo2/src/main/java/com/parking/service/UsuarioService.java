
package com.parking.service;

import com.parking.dao.UsuarioDAO;
import com.parking.model.Usuario;
import java.util.List;

public class UsuarioService {
    
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    
    public Usuario login(String user, String pass){
        return usuarioDAO.login(user, pass);
    }
    
    public boolean actualizar(Usuario u){
        return usuarioDAO.actualizar(u);
    }
    
    public boolean crear(Usuario u){
        return usuarioDAO.crear(u);
    }
    
    public List<Usuario> listar(){
        return  usuarioDAO.listar();
    } 
    
    public boolean eliminarUsuario(int id){
        return usuarioDAO.eliminar(id);
    }
    
    
    public boolean actualizarUsuario(Usuario u){
        return usuarioDAO.actualizarUsuario(u);
    }
    
}
