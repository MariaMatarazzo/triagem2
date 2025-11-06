package com.ger_Triagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ger_Triagem.entities.triagem;
import com.ger_Triagem.repository.triagemRepository;

@Service
public class triagemService {

    private final triagemRepository triagemRepository;

    @Autowired
    public triagemService(triagemRepository triagemRepository) {
        this.triagemRepository = triagemRepository;
    }

    public List<triagem> getAllTriagens() {
        return triagemRepository.findAll();
    }

    public triagem getTriagemById(Long id) {
        return triagemRepository.findById(id).orElse(null);
    }

    public triagem salvarTriagem(triagem triagem) {
        return triagemRepository.save(triagem);
    }

    public triagem updateTriagem(Long id, triagem updatedTriagem) {
        Optional<triagem> existente = triagemRepository.findById(id);
        if (existente.isPresent()) {
            updatedTriagem.setId(id);
            return triagemRepository.save(updatedTriagem);
        }
        return null;
    }

    public boolean deleteTriagem(Long id) {
        if (triagemRepository.existsById(id)) {
            triagemRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
