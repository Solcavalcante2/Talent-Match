package com.metroform.talentmatch.controller;

import com.metroform.talentmatch.model.Vaga;
import com.metroform.talentmatch.service.VagaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vagas")
public class VagaController {

    private final VagaService service;

    public VagaController(VagaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Vaga> listar() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public Vaga buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Vaga criar(@RequestBody Vaga vaga) {
        return service.salvar(vaga);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}