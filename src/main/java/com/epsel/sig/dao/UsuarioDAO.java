package com.epsel.sig.dao;

import com.epsel.sig.model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    
    // Lista estática en memoria para reemplazar la base de datos
    private static final List<Usuario> usuariosEnMemoria = new ArrayList<>();
    
    // Bloque estático para inicializar los 20 usuarios por defecto
    static {
        for (int i = 1; i <= 20; i++) {
            Usuario u = new Usuario();
            u.setId(i);
            u.setNombre("Usuario " + i);
            u.setCorreo("usuario" + i + "@epsel.com.pe");
            u.setPassword("123456");
            
            // Asignar roles variados
            if (i <= 3) u.setRol("admin");
            else if (i <= 10) u.setRol("empleado");
            else u.setRol("abonado");
            
            u.setEstado(i % 2 == 0 ? "Válido" : "Pendiente");
            u.setFechaCreacion("2026-07-18 10:00:00");
            
            usuariosEnMemoria.add(u);
        }
    }
    
    // Obtener todos los usuarios
    public List<Usuario> obtenerTodos() {
        return new ArrayList<>(usuariosEnMemoria);
    }

    // Validar usuario (Cambiar estado de Pendiente a Válido)
    public boolean validarUsuario(int id) {
        for (Usuario u : usuariosEnMemoria) {
            if (u.getId() == id) {
                u.setEstado("Válido");
                return true;
            }
        }
        return false;
    }

    // Borrar usuario
    public boolean borrarUsuario(int id) {
        return usuariosEnMemoria.removeIf(u -> u.getId() == id);
    }
}
