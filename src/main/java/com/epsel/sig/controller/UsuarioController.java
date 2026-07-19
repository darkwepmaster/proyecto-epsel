package com.epsel.sig.controller;

import com.epsel.sig.dao.UsuarioDAO;
import com.epsel.sig.model.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        List<Usuario> usuarios = usuarioDAO.obtenerTodos();
        return ResponseEntity.ok(usuarios);
    }

    @PutMapping("/{id}/validar")
    public ResponseEntity<Map<String, Object>> validarUsuario(@PathVariable int id) {
        boolean exito = usuarioDAO.validarUsuario(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", exito);
        if (exito) {
            response.put("message", "Usuario validado correctamente");
        } else {
            response.put("message", "No se pudo validar el usuario");
        }
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> borrarUsuario(@PathVariable int id) {
        boolean exito = usuarioDAO.borrarUsuario(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", exito);
        if (exito) {
            response.put("message", "Usuario eliminado correctamente");
        } else {
            response.put("message", "No se pudo eliminar el usuario");
        }
        return ResponseEntity.ok(response);
    }
}
