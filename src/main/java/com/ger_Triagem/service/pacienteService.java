package com.ger_Triagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ger_Triagem.entities.paciente;
import com.ger_Triagem.repository.pacienteRepository;



@Service
public class pacienteService {

    private final pacienteRepository pacienteRepository;

    @Autowired
    public pacienteService(pacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public List<paciente> getAllPacientes() {
        return pacienteRepository.findAll();
    }

    public paciente getPacienteById(Long id) {
        return pacienteRepository.findById(id).orElse(null);
    }

    public paciente salvarPaciente(paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    public paciente updatePaciente(Long id, paciente updatedPaciente) {
        Optional<paciente> existente = pacienteRepository.findById(id);
        if (existente.isPresent()) {
            updatedPaciente.setId(id);
            return pacienteRepository.save(updatedPaciente);
        }
        return null;
    }

    public boolean deletePaciente(Long id) {
        if (pacienteRepository.existsById(id)) {
            pacienteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
