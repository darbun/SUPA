package com.autenticacion.usuario.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.autenticacion.usuario.DTO.listadoDTO;
import com.autenticacion.usuario.model.Usuario;
import com.autenticacion.usuario.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository){
        this.repository = repository;
    }

    public List<listadoDTO> listar(){
        List<Usuario> usuario= repository.findAll();
        List<listadoDTO> lista = new ArrayList<>();

        for(Usuario x : usuario){
            listadoDTO dto = new listadoDTO();
            dto.setNombre(x.getNombre());
            dto.setEmail(x.getEmail());
            dto.setDireccion(x.getDireccion());
            
            lista.add(dto);
        }

        return lista;
    }

    public Usuario guardarUsuario(Usuario usuario){
        return repository.save(usuario);
    }

    public void eliminarUsuario(Integer id){
        repository.deleteById(id);
    }

    public Optional<Usuario> buscarPorId(Integer id){
        return repository.findById(id); 
    }

}
