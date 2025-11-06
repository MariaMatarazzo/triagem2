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

import com.ger_Triagem.entities.triagem;
import com.ger_Triagem.service.triagemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/triagem")
public class triagemController {

    private final triagemService triagemService;

    @Autowired
    public triagemController(triagemService triagemService) {
        this.triagemService = triagemService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<triagem> buscarTriagemPorId(@PathVariable Long id) {
        triagem triagem = triagemService.getTriagemById(id);
        return triagem != null ? ResponseEntity.ok(triagem) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<triagem>> listarTodasTriagens() {
        return ResponseEntity.ok(triagemService.getAllTriagens());
    }

    @PostMapping
    public ResponseEntity<triagem> salvarTriagem(@RequestBody @Valid triagem triagem) {
        triagem salva = triagemService.salvarTriagem(triagem);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<triagem> atualizarTriagem(@PathVariable Long id, @RequestBody triagem triagem) {
        triagem atualizada = triagemService.updateTriagem(id, triagem);
        return atualizada != null ? ResponseEntity.ok(atualizada) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTriagem(@PathVariable Long id) {
        return triagemService.deleteTriagem(id) ?
                ResponseEntity.status(HttpStatus.NO_CONTENT).build() :
                ResponseEntity.notFound().build();
    }
}
