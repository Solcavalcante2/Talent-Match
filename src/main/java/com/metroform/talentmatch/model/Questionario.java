package com.talentmatch.controller;

import com.talentmatch.model.Pergunta;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class QuestionarioRankingController {

    private final List<Pergunta> perguntas = new ArrayList<>();
    private final AtomicLong perguntaIdSeq = new AtomicLong(1);

    @GetMapping("/perguntas")
    public List<Pergunta> listarPerguntas(@RequestParam(required = false) String vaga) {
        if (vaga == null || vaga.isBlank()) {
            return perguntas;
        }
        String filtro = vaga.trim().toLowerCase();
        return perguntas.stream()
                .filter(p -> p.getVaga() != null && p.getVaga().toLowerCase().contains(filtro))
                .toList();
    }

    @PostMapping("/perguntas")
    public ResponseEntity<Pergunta> criarPergunta(@RequestBody Pergunta pergunta) {
        pergunta.setId(perguntaIdSeq.getAndIncrement());
        if (pergunta.getPeso() == null) {
            pergunta.setPeso(10);
        }
        perguntas.add(pergunta);
        return ResponseEntity.status(HttpStatus.CREATED).body(pergunta);
    }
}