package com.metroform.talentmatch.service;

import com.metroform.talentmatch.model.Candidato;
import com.metroform.talentmatch.repository.CandidatoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CandidatoService {

    private final CandidatoRepository repository;

    public CandidatoService(CandidatoRepository repository) {
        this.repository = repository;
    }

    public List<Candidato> listarTodos() {
        return repository.findAll();
    }

    public Candidato buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Candidato salvar(Candidato candidato) {
        return repository.save(candidato);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}