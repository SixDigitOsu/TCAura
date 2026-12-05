
package com.guridex.view;

import com.guridex.model.Equipe;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class EquipesView extends VBox {

    private final Label titulo = new Label("Minhas equipes");
    private final ListView<Equipe> listaEquipes = new ListView<>();

    private final Button btnCriar = new Button("Criar equipe");
    private final Button btnExcluir = new Button("Excluir equipe");
    private final Button btnVoltar = new Button("Voltar");
    private final Button btnAdicionarPokemon = new Button("Adicionar Pokémon");
    private final Button btnGerenciarPokemon = new Button("Gerenciar Pokémon");
    private final Button btnAnalisar = new Button("Analisar equipe");

    private final Label mensagem = new Label();

    public EquipesView() {

        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        listaEquipes.setPrefHeight(300);
        listaEquipes.setMaxWidth(400);

        listaEquipes.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Equipe equipe, boolean vazio) {
                super.updateItem(equipe, vazio);

                if (vazio || equipe == null) {
                    setText(null);
                } else {
                    setText("Equipe #" + equipe.getIdEquipe());
                }
            }
        });

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(25));

        getChildren().addAll(
                titulo,
                listaEquipes,
                btnCriar,
                btnAdicionarPokemon,
                btnGerenciarPokemon,
                btnAnalisar,
                btnExcluir,
                btnVoltar,
                mensagem
        );
    }

    public Button getBtnGerenciarPokemon() {
        return btnGerenciarPokemon;
    }

    public Button getBtnAdicionarPokemon() {
        return btnAdicionarPokemon;
    }

    public Button getBtnAnalisar() {
        return btnAnalisar;
    }

    public ListView<Equipe> getListaEquipes() {
        return listaEquipes;
    }

    public Button getBtnCriar() {
        return btnCriar;
    }

    public Button getBtnExcluir() {
        return btnExcluir;
    }

    public Button getBtnVoltar() {
        return btnVoltar;
    }

    public void mostrarMensagem(String texto) {
        mensagem.setText(texto);
    }
}
