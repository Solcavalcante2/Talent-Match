package com.talentmatch.model;

public class Pergunta {
    private Long id;
    private String vaga;
    private String texto;
    private Integer peso;

    public Pergunta() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getVaga() { return vaga; }
    public void setVaga(String vaga) { this.vaga = vaga; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public Integer getPeso() { return peso; }
    public void setPeso(Integer peso) { this.peso = peso; }
}
}