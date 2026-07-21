package com.metroform.talentmatch.controller;

import com.metroform.talentmatch.model.Candidatura;
import com.metroform.talentmatch.service.RankingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ranking")
public class RankingController {

    private final RankingService service;

    public RankingController(RankingService service) {
        this.service = service;
    }

    @GetMapping("/vaga/{vagaId}")
    public List<Candidatura> ranking(@PathVariable Long vagaId) {
        return service.gerarRankingPorVaga(vagaId);
    }
}