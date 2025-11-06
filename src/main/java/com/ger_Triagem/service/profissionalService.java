package com.ger_Triagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ger_Triagem.entities.profissional;
import com.ger_Triagem.repository.profissionalRepository;



@Service
public class profissionalService {

    private final profissionalRepository profissionalRepository;

    @Autowired
    public profissionalService(profissionalRepository profissionalRepository) {
        this.profissionalRepository = profissionalRepository;
    }

    public List<profissional> getAllProfissionais() {
        return profissionalRepository.findAll();
    }

    public profissional getProfissionalById(Long id) {
        return profissionalRepository.findById(id).orElse(null);
    }

    public profissional salvarProfissional(profissional profissional) {
        return profissionalRepository.save(profissional);
    }

    public profissional updateProfissional(Long id, profissional updatedProfissional) {
        Optional<profissional> existente = profissionalRepository.findById(id);
        if (existente.isPresent()) {
            updatedProfissional.setId(id);
            return profissionalRepository.save(updatedProfissional);
        }
        return null;
    }

    public boolean deleteProfissional(Long id) {
        if (profissionalRepository.existsById(id)) {
            profissionalRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
