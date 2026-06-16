package com.template;

public class BasketDTO {
    private int id;
    private String nome;
    private String posicao;
    private double pontosPorJogo;
    private String time;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    public double getPontosPorJogo() {
        return pontosPorJogo;
    }

    public void setPontosPorJogo(double pontosPorJogo) {
        this.pontosPorJogo = pontosPorJogo;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}