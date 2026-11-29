
package com.guridex.model;

public class EquipePokemon {
    private int idEquipe;
    private int idPokemon;
    private int posicao;

    public EquipePokemon() {
    }

    public EquipePokemon(int idEquipe, int idPokemon, int posicao) {
        this.idEquipe = idEquipe;
        this.idPokemon = idPokemon;
        this.posicao = posicao;
    }

    public int getIdEquipe() {
        return idEquipe;
    }

    public void setIdEquipe(int idEquipe) {
        this.idEquipe = idEquipe;
    }

    public int getIdPokemon() {
        return idPokemon;
    }

    public void setIdPokemon(int idPokemon) {
        this.idPokemon = idPokemon;
    }

    public int getPosicao() {
        return posicao;
    }

    public void setPosicao(int posicao) {
        this.posicao = posicao;
    }
}
