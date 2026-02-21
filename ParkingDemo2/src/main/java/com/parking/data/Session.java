
package com.parking.data;

import com.parking.model.Usuario;


public class Session {
    
    private static Usuario usuarioActual;
    
    public static Usuario getUsuarioActual(){
        return usuarioActual;
    }
    
    public static void setUsuarioActual(Usuario u){
        usuarioActual = u;
    }
    
    public static void cerrar(){
        usuarioActual = null;
    }
    
    public static boolean  isActiva(){
        return usuarioActual != null;
    }
    
    
}
