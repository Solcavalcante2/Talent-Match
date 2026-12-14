package com.talentmatch.controller;

import com.talentmatch.model.Candidato;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ranking")
@CrossOrigin(origins = "*")
public class RankingController {

    // Troque esta referência pelo seu Service ou Repository de Candidato
    private final CandidatoService candidatoService;

    public RankingController(CandidatoService candidatoService) {
        this.candidatoService = candidatoService;
    }

    // 1. Lista o ranking ordenado por pontuação (com filtro opcional por vaga/cargo)
    @GetMapping
    public List<Candidato> listarRanking(@RequestParam(required = false) String vaga) {
        return candidatoService.listarTodos().stream()
                .filter(c -> vaga == null || vaga.isBlank()
                        || (c.getCargoDesejado() != null
                        && c.getCargoDesejado().toLowerCase().contains(vaga.trim().toLowerCase())))
                .sorted(Comparator.comparing(
                        c -> c.getPontuacao() == null ? 0 : c.getPontuacao(),
                        Comparator.reverseOrder()
                ))
                .toList();
    }

    // 2. Atualiza ou soma a pontuação do candidato após responder o questionário
    @PostMapping("/{candidatoId}/pontuacao")
    public ResponseEntity<Candidato> registrarPontuacao(
            @PathVariable Long candidatoId,
            @RequestBody Map<String, Integer> body) {

        int pontos = body.getOrDefault("pontuacao", 0);
        Candidato atualizado = candidatoService.atualizarPontuacao(candidatoId, pontos);

        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(atualizado);
    }
}