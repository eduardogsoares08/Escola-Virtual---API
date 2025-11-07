package com.example.escola_api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "alunos")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String nomeAluno;

    @Column(nullable = false, length = 60)
    private String materia;

    @Column(nullable = false)
    private Integer faltas;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal trabalho;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal prova;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal media;

    /* getters e setters */
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeAluno() {
        return nomeAluno;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public Integer getFaltas() {
        return faltas;
    }

    public void setFaltas(Integer faltas) {
        this.faltas = faltas;
    }

    public BigDecimal getTrabalho() {
        return trabalho;
    }

    public void setTrabalho(BigDecimal trabalho) {
        this.trabalho = trabalho;
    }

    public BigDecimal getProva() {
        return prova;
    }

    public void setProva(BigDecimal prova) {
        this.prova = prova;
    }

    public BigDecimal getMedia() {
        return media;
    }

    public void setMedia(BigDecimal media) {
        this.media = media;
    }
}
