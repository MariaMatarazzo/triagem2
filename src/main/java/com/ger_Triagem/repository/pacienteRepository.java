package com.ger_Triagem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ger_Triagem.entities.paciente;


public interface pacienteRepository extends JpaRepository<paciente, Long> {

}
