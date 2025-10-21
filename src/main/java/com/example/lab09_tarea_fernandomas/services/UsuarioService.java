package com.example.lab09_tarea_fernandomas.services;

import com.example.lab09_tarea_fernandomas.model.Usuario;

import java.util.List;


public interface UsuarioService {
    Usuario registrar(Usuario usuario);
    Usuario actualizar(Usuario usuario);
    void eliminar(Integer id);
    Usuario obtenerPorId(Integer id);
    List<Usuario> listar();
}
