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

import com.ger_Triagem.entities.profissional;
import com.ger_Triagem.service.profissionalService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/profissional")
public class profissionalController {

    private final profissionalService profissionalService;

    @Autowired
    public profissionalController(profissionalService profissionalService) {
        this.profissionalService = profissionalService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<profissional> buscarProfissionalPorId(@PathVariable Long id) {
        profissional profissional = profissionalService.getProfissionalById(id);
        return profissional != null ? ResponseEntity.ok(profissional) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<profissional>> listarTodosProfissionais() {
        return ResponseEntity.ok(profissionalService.getAllProfissionais());
    }

    @PostMapping
    public ResponseEntity<profissional> salvarProfissional(@RequestBody @Valid profissional profissional) {
        profissional salvo = profissionalService.salvarProfissional(profissional);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<profissional> atualizarProfissional(@PathVariable Long id, @RequestBody profissional profissional) {
        profissional atualizado = profissionalService.updateProfissional(id, profissional);
        return atualizado != null ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProfissional(@PathVariable Long id) {
        return profissionalService.deleteProfissional(id) ?
                ResponseEntity.status(HttpStatus.NO_CONTENT).build() :
                ResponseEntity.notFound().build();
    }
}
