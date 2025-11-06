package com.ger_Triagem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ger_Triagem.entities.alerta;
import com.ger_Triagem.service.alertaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/alerta")
public class alertaController {

    private final alertaService alertaService;

    @Autowired
    public alertaController(alertaService alertaService) {
        this.alertaService = alertaService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<alerta> buscarAlertaPorId(@PathVariable Long id) {
        alerta alerta = alertaService.getAlertaById(id);
        return alerta != null ? ResponseEntity.ok(alerta) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<alerta>> listarTodosAlertas() {
        return ResponseEntity.ok(alertaService.getAllAlertas());
    }

    @PostMapping
    public ResponseEntity<alerta> salvarAlerta(@RequestBody @Valid alerta alerta) {
        alerta salvo = alertaService.salvarAlerta(alerta);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<alerta> atualizarAlerta(@PathVariable Long id, @RequestBody alerta alerta) {
        alerta atualizado = alertaService.updateAlerta(id, alerta);
        return atualizado != null ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAlerta(@PathVariable Long id) {
        return alertaService.deleteAlerta(id) ?
                ResponseEntity.status(HttpStatus.NO_CONTENT).build() :
                ResponseEntity.notFound().build();
    }
}
