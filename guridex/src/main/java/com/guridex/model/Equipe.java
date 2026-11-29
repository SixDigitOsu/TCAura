
package com.guridex.model;

public class Equipe {
    private int idEquipe;
    private int idUsuario;

    public Equipe() {
    }

    public Equipe(int idEquipe, int idUsuario) {
        this.idEquipe = idEquipe;
        this.idUsuario = idUsuario;
    }

    public int getIdEquipe() {
        return idEquipe;
    }

    public void setIdEquipe(int idEquipe) {
        this.idEquipe = idEquipe;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
}
