
package com.guridex.model;

public class Pokemon {
    private int idPokemon;
    private String nome;
    private String status;
    private int idTipo1;
    private Integer idTipo2;
    private String habilidade;
    private String nature;

    public Pokemon() {
    }

    public Pokemon(int idPokemon, String nome, String status, int idTipo1,
                   Integer idTipo2, String habilidade, String nature) {
        this.idPokemon = idPokemon;
        this.nome = nome;
        this.status = status;
        this.idTipo1 = idTipo1;
        this.idTipo2 = idTipo2;
        this.habilidade = habilidade;
        this.nature = nature;
    }

    public int getIdPokemon() {
        return idPokemon;
    }

    public void setIdPokemon(int idPokemon) {
        this.idPokemon = idPokemon;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getIdTipo1() {
        return idTipo1;
    }

    public void setIdTipo1(int idTipo1) {
        this.idTipo1 = idTipo1;
    }

    public Integer getIdTipo2() {
        return idTipo2;
    }

    public void setIdTipo2(Integer idTipo2) {
        this.idTipo2 = idTipo2;
    }

    public String getHabilidade() {
        return habilidade;
    }

    public void setHabilidade(String habilidade) {
        this.habilidade = habilidade;
    }

    public String getNature() {
        return nature;
    }

    public void setNature(String nature) {
        this.nature = nature;
    }
}
