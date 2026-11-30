
package com.guridex.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;

public class PokemonSearchView extends VBox {

    private final TextField campoPesquisa = new TextField();
    private final ListView<String> listaPokemon = new ListView<>();
    private final Label titulo = new Label("Pesquisar Pokémon");
    private TextArea areaDetalhes;
    private final Button btnEquipes = new Button("Minhas equipes");
    private final Button btnAdicionarEquipe = new Button("Adicionar à equipe");

    public PokemonSearchView() {

        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        campoPesquisa.setPromptText("Digite o nome de um Pokémon...");

        listaPokemon.setPrefHeight(350);
        listaPokemon.setMaxWidth(400);

        areaDetalhes = new TextArea();
        areaDetalhes.setEditable(false);
        areaDetalhes.setWrapText(true);
        areaDetalhes.setPromptText("Selecione um Pokémon para ver seus detalhes.");
        areaDetalhes.setPrefHeight(180);

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(25));
        getChildren().addAll(
        titulo,
        campoPesquisa,
        listaPokemon,
        areaDetalhes,
        btnAdicionarEquipe,
        btnEquipes
        );
    }

    public Button getBtnAdicionarEquipe() {
    return btnAdicionarEquipe;
}

    public Button getBtnEquipes() {
    return btnEquipes;
    }

    public TextArea getAreaDetalhes() {
    return areaDetalhes;
    }

    public TextField getCampoPesquisa() {
        return campoPesquisa;
    }

    public ListView<String> getListaPokemon() {
        return listaPokemon;
    }
}
