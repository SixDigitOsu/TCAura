
package com.guridex.model;

import java.math.BigDecimal;

public class Golpe {
    private int idGolpe;
    private String nome;
    private int idTipo;
    private Integer dano;
    private int pp;
    private BigDecimal precisao;
    private String efeito;
    private String nomeTipo;
    private int slot;

    public Golpe() {
    }

    public int getSlot() {
    return slot;
}

public void setSlot(int slot) {
    this.slot = slot;
}

    public String getNomeTipo() {
    return nomeTipo;
}

public void setNomeTipo(String nomeTipo) {
    this.nomeTipo = nomeTipo;
}

    public Golpe(int idGolpe, String nome, int idTipo, Integer dano,
                 int pp, BigDecimal precisao, String efeito) {
        this.idGolpe = idGolpe;
        this.nome = nome;
        this.idTipo = idTipo;
        this.dano = dano;
        this.pp = pp;
        this.precisao = precisao;
        this.efeito = efeito;
    }

    public int getIdGolpe() {
        return idGolpe;
    }

    public void setIdGolpe(int idGolpe) {
        this.idGolpe = idGolpe;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(int idTipo) {
        this.idTipo = idTipo;
    }

    public Integer getDano() {
        return dano;
    }

    public void setDano(Integer dano) {
        this.dano = dano;
    }

    public int getPp() {
        return pp;
    }

    public void setPp(int pp) {
        this.pp = pp;
    }

    public BigDecimal getPrecisao() {
        return precisao;
    }

    public void setPrecisao(BigDecimal precisao) {
        this.precisao = precisao;
    }

    public String getEfeito() {
        return efeito;
    }

    public void setEfeito(String efeito) {
        this.efeito = efeito;
    }
}
