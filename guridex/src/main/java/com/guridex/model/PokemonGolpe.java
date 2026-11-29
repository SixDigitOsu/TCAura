
package com.guridex.model;

public class PokemonGolpe {
    private int idPokemon;
    private int slot;
    private int idGolpe;

    public PokemonGolpe() {
    }

    public PokemonGolpe(int idPokemon, int slot, int idGolpe) {
        this.idPokemon = idPokemon;
        this.slot = slot;
        this.idGolpe = idGolpe;
    }

    public int getIdPokemon() {
        return idPokemon;
    }

    public void setIdPokemon(int idPokemon) {
        this.idPokemon = idPokemon;
    }

    public int getSlot() {
        return slot;
    }

    public void setSlot(int slot) {
        this.slot = slot;
    }

    public int getIdGolpe() {
        return idGolpe;
    }

    public void setIdGolpe(int idGolpe) {
        this.idGolpe = idGolpe;
    }
}
