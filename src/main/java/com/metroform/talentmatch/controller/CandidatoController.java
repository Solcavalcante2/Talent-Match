package com.metroform.talentmatch.controller;

import com.metroform.talentmatch.model.Candidato;
import com.metroform.talentmatch.service.CandidatoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/candidatos")
public class CandidatoController {

    private final CandidatoService service;

    public CandidatoController(CandidatoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Candidato> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Candidato buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Candidato criar(@RequestBody Candidato candidato) {
        return service.salvar(candidato);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}