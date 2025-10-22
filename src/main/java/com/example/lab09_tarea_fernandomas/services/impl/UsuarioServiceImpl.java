package com.example.lab09_tarea_fernandomas.services.impl;

import com.example.lab09_tarea_fernandomas.model.Usuario;
import com.example.lab09_tarea_fernandomas.repository.UsuarioRepository;
import com.example.lab09_tarea_fernandomas.services.UsuarioService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    @Override
    public Usuario registrar(Usuario usuario) {
        if (usuario.getId()==null){
            usuario.setId(generarNuevoId());
        }
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario actualizar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public void eliminar(Integer id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public Usuario obtenerPorId(Integer id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    @Override
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }


    private Integer generarNuevoId(){
        List<Usuario> todos=usuarioRepository.findAll();

        if(todos.isEmpty()){
            return 1;
        }

        List<Integer> ids=todos.stream()
                .map(Usuario::getId)
                .sorted()
                .toList();

        for(int i=1;i<=ids.size();i++){
            if (!ids.contains(i)){
                return i;
            }
        }

        return ids.get(ids.size()-1)+1;

    }
}
