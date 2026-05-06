package com.autenticacion.usuario.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.autenticacion.usuario.DTO.listadoDTO;
import com.autenticacion.usuario.model.Usuario;
import com.autenticacion.usuario.service.UsuarioService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service){
        this.service = service;
    }

    @GetMapping
    public List<listadoDTO> listar(){
        return service.listar();
    }

    @PostMapping("/agregar")
    public Usuario agregar(@RequestBody Usuario nuevo ) {
        return service.guardarUsuario(nuevo);
    }

    @DeleteMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id){
        Optional<Usuario> user = service.buscarPorId(id);
        if (user.isPresent()){
            service.eliminarUsuario(id);
            return "Usuario eliminado";
        } else {
            return "Usuario con id ¨¨"+id+"¨¨ no encontrado";
        }
    }

    
}
