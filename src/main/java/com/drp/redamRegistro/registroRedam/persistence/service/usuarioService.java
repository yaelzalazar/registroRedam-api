package com.drp.redamRegistro.registroRedam.persistence.service;

import com.drp.redamRegistro.registroRedam.persistence.entities.usuarios;
import com.drp.redamRegistro.registroRedam.persistence.repository.usuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class usuarioService {

    private final usuarioRepository repository;

    public usuarioService(usuarioRepository repository) {
        this.repository = repository;
    }

    public usuarios crear(usuarios usuario) {
        return repository.save(usuario);
    }

    public List<usuarios> listar() {
        return repository.findAll();
    }

    public usuarios actualizar(Integer id, usuarios usuario) {
        usuario.setId(id);
        return repository.save(usuario);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
