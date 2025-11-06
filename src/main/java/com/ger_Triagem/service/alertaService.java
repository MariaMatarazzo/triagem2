package com.ger_Triagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ger_Triagem.entities.alerta;
import com.ger_Triagem.repository.alertaRepository;

@Service
public class alertaService {

    private final alertaRepository alertaRepository;

    @Autowired
    public alertaService(alertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    public List<alerta> getAllAlertas() {
        return alertaRepository.findAll();
    }

    public alerta getAlertaById(Long id) {
        return alertaRepository.findById(id).orElse(null);
    }

    public alerta salvarAlerta(alerta alerta) {
        return alertaRepository.save(alerta);
    }

    public alerta updateAlerta(Long id, alerta updatedAlerta) {
        Optional<alerta> existente = alertaRepository.findById(id);
        if (existente.isPresent()) {
            updatedAlerta.setId(id);
            return alertaRepository.save(updatedAlerta);
        }
        return null;
    }

    public boolean deleteAlerta(Long id) {
        if (alertaRepository.existsById(id)) {
            alertaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
