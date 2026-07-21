package com.metroform.talentmatch.util;

import com.metroform.talentmatch.model.Resposta;
import java.util.List;

public class CalculadoraPontuacao {

    public static Double calcularPontuacaoFinal(List<Resposta> respostas) {
        if (respostas == null || respostas.isEmpty()) return 0.0;

        double somaPonderada = 0.0;
        double somaPesos = 0.0;

        for (Resposta r : respostas) {
            double peso = r.getPergunta().getPeso() != null ? r.getPergunta().getPeso() : 1.0;
            double pontuacao = r.getPontuacao() != null ? r.getPontuacao() : 0.0;

            somaPonderada += pontuacao * peso;
            somaPesos += peso;
        }

        return somaPesos == 0 ? 0.0 : somaPonderada / somaPesos;
    }
}
