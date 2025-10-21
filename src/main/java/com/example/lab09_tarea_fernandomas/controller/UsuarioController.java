package com.example.lab09_tarea_fernandomas.controller;



import com.example.lab09_tarea_fernandomas.model.Usuario;
import com.example.lab09_tarea_fernandomas.services.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String usuarioPrincipal(){
        return "forward:/layout.html";
    }

    @GetMapping("/data")
    @ResponseBody
    public List<Usuario> obtenerUsuarios() {
        return usuarioService.listar();
    }

    @GetMapping("/{id}")
    @ResponseBody
    public Usuario obtenerUsuarioPorId(@PathVariable Integer id){
        return usuarioService.obtenerPorId(id);
    }

    // === Carga una vista parcial ===
    @GetMapping("/contenido")
    public String contenidoUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioService.listar());
        return "forward:/usuario/listar.html";
    }

    @PostMapping
    @ResponseBody
    public String crearUsuario(@RequestBody Usuario usuario){
        usuarioService.registrar(usuario);
        return "Usuario creado exitosamente";
    }


    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable Integer id, Model model){
        model.addAttribute("idUsuario",id);
        return "forward:/usuario/editar.html";
    }


    @PutMapping("/{id}")
    @ResponseBody
    public String actualizarUsuario(@PathVariable Integer id, @RequestBody Usuario usuario){
        usuario.setId(id);
        usuarioService.actualizar(usuario);
        return "Usuario actualizado correctamente";
    }



    @DeleteMapping("/{id}")
    @ResponseBody
    public String eliminarUsuario(@PathVariable Integer id){
        usuarioService.eliminar(id);
        return "Usuario eliminado correctamente";
    }
}
