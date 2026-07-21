package com.metroform.talentmatch.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "vagas")
public class Vaga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;
    private String requisitos;

    @OneToOne(mappedBy = "vaga", cascade = CascadeType.ALL)
    private Questionario questionario;

    @OneToMany(mappedBy = "vaga", cascade = CascadeType.ALL)
    private List<Candidatura> candidaturas;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getRequisitos() { return requisitos; }
    public void setRequisitos(String requisitos) { this.requisitos = requisitos; }
    public Questionario getQuestionario() { return questionario; }
    public void setQuestionario(Questionario questionario) { this.questionario = questionario; }
    public List<Candidatura> getCandidaturas() { return candidaturas; }
    public void setCandidaturas(List<Candidatura> candidaturas) { this.candidaturas = candidaturas; }
}