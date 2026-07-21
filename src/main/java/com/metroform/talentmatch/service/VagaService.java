package com.metroform.talentmatch.service;

import com.metroform.talentmatch.model.Vaga;
import com.metroform.talentmatch.repository.VagaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VagaService {

    private final VagaRepository repository;

    public VagaService(VagaRepository repository) {
        this.repository = repository;
    }

    public List<Vaga> listarTodas() {
        return repository.findAll();
    }

    public Vaga buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Vaga salvar(Vaga vaga) {
        return repository.save(vaga);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}