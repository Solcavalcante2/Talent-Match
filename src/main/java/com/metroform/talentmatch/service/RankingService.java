package com.metroform.talentmatch.service;

import com.metroform.talentmatch.model.Candidatura;
import com.metroform.talentmatch.repository.CandidaturaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RankingService {

    private final CandidaturaRepository repository;

    public RankingService(CandidaturaRepository repository) {
        this.repository = repository;
    }

    public List<Candidatura> gerarRankingPorVaga(Long vagaId) {
        return repository.findByVagaIdOrderByPontuacaoFinalDesc(vagaId);
    }
}
