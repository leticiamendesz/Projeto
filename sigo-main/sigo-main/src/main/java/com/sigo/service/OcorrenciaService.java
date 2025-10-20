package com.sigo.service;

import com.sigo.model.Ocorrencia;
import com.sigo.repository.OcorrenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OcorrenciaService {
    private final OcorrenciaRepository repo;

    public OcorrenciaService(OcorrenciaRepository repo) {
        this.repo = repo;
    }

    public List<Ocorrencia> findAll() { return repo.findAll(); }
    public Optional<Ocorrencia> findById(Long id) { return repo.findById(id); }
    public Ocorrencia save(Ocorrencia o) { return repo.save(o); }
    public void delete(Long id) { repo.deleteById(id); }
}
