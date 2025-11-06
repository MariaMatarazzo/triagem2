package com.ger_Triagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ger_Triagem.entities.usuario;
import com.ger_Triagem.repository.usuarioRepository;

@Service
public class usuarioService {

    private final usuarioRepository usuarioRepository;

    @Autowired
    public usuarioService(usuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<usuario> getAllUsuarios() {
        return usuarioRepository.findAll();
    }

    public usuario getUsuarioById(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public usuario salvarUsuario(usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public usuario updateUsuario(Long id, usuario updatedUsuario) {
        Optional<usuario> existente = usuarioRepository.findById(id);
        if (existente.isPresent()) {
            updatedUsuario.setId(id);
            return usuarioRepository.save(updatedUsuario);
        }
        return null;
    }

    public boolean deleteUsuario(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
