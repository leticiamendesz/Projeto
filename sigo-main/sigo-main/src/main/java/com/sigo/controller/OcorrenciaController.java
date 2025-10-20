package com.sigo.controller;

import com.sigo.model.Ocorrencia;
import com.sigo.service.OcorrenciaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/ocorrencias")
public class OcorrenciaController {
    private final OcorrenciaService service;

    public OcorrenciaController(OcorrenciaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ocorrencia> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Ocorrencia> getOne(@PathVariable Long id) {
        return service.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Ocorrencia> create(@Valid @RequestBody Ocorrencia o) {
        Ocorrencia saved = service.save(o);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ocorrencia> update(@PathVariable Long id, @Valid @RequestBody Ocorrencia o) {
        return service.findById(id).map(existing -> {
            existing.setTitulo(o.getTitulo());
            existing.setDescricao(o.getDescricao());
            Ocorrencia updated = service.save(existing);
            return ResponseEntity.ok(updated);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
