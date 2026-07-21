package com.metroform.talentmatch.model;

import jakarta.persistence.*;

@Entity
@Table(name = "perguntas")
public class Pergunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String texto;
    private Double peso; // usado no cálculo de pontuação

    @ManyToOne
    @JoinColumn(name = "questionario_id")
    private Questionario questionario;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }
    public Questionario getQuestionario() { return questionario; }
    public void setQuestionario(Questionario questionario) { this.questionario = questionario; }
}