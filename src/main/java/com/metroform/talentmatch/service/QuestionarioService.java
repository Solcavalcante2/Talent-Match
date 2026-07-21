package com.metroform.talentmatch.service;

import com.metroform.talentmatch.model.Questionario;
import com.metroform.talentmatch.model.Resposta;
import com.metroform.talentmatch.model.Candidatura;
import com.metroform.talentmatch.repository.QuestionarioRepository;
import com.metroform.talentmatch.repository.RespostaRepository;
import com.metroform.talentmatch.repository.CandidaturaRepository;
import com.metroform.talentmatch.util.CalculadoraPontuacao;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestionarioService {

    private final QuestionarioRepository questionarioRepository;
    private final RespostaRepository respostaRepository;
    private final CandidaturaRepository candidaturaRepository;

    public QuestionarioService(QuestionarioRepository questionarioRepository,
                                RespostaRepository respostaRepository,
                                CandidaturaRepository candidaturaRepository) {
        this.questionarioRepository = questionarioRepository;
        this.respostaRepository = respostaRepository;
        this.candidaturaRepository = candidaturaRepository;
    }

    public Questionario salvar(Questionario questionario) {
        return questionarioRepository.save(questionario);
    }

    public Candidatura responderQuestionario(Long candidaturaId, List<Resposta> respostas) {
        Candidatura candidatura = candidaturaRepository.findById(candidaturaId)
                .orElseThrow(() -> new RuntimeException("Candidatura não encontrada"));

        for (Resposta r : respostas) {
            r.setCandidatura(candidatura);
        }
        respostaRepository.saveAll(respostas);

        Double pontuacao = CalculadoraPontuacao.calcularPontuacaoFinal(respostas);
        candidatura.setPontuacaoFinal(pontuacao);

        return candidaturaRepository.save(candidatura);
    }
}