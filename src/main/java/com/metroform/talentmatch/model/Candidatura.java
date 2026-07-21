package com.metroform.talentmatch.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "candidaturas")
public class Candidatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "candidato_id")
    private Candidato candidato;

    @ManyToOne
    @JoinColumn(name = "vaga_id")
    private Vaga vaga;

    @OneToMany(mappedBy = "candidatura", cascade = CascadeType.ALL)
    private List<Resposta> respostas;

    private Double pontuacaoFinal;

    @Enumerated(EnumType.STRING)
    private StatusCandidatura status; // PENDENTE, APROVADO, REPROVADO

    public enum StatusCandidatura {
        PENDENTE, APROVADO, REPROVADO
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Candidato getCandidato() { return candidato; }
    public void setCandidato(Candidato candidato) { this.candidato = candidato; }
    public Vaga getVaga() { return vaga; }
    public void setVaga(Vaga vaga) { this.vaga = vaga; }
    public List<Resposta> getRespostas() { return respostas; }
    public void setRespostas(List<Resposta> respostas) { this.respostas = respostas; }
    public Double getPontuacaoFinal() { return pontuacaoFinal; }
    public void setPontuacaoFinal(Double pontuacaoFinal) { this.pontuacaoFinal = pontuacaoFinal; }
    public StatusCandidatura getStatus() { return status; }
    public void setStatus(StatusCandidatura status) { this.status = status; }
}