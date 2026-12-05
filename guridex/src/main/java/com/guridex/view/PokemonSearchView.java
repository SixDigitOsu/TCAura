
package com.guridex.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;

public class PokemonSearchView extends VBox {

    private final TextField campoPesquisa = new TextField();
    private final ListView<String> listaPokemon = new ListView<>();
    private final Label titulo = new Label("Pesquisar Pokémon");
    private final TextArea areaDetalhes = new TextArea();

    private final Button btnEquipes = new Button("Minhas equipes");
    private final Button btnAdicionarEquipe = new Button("Adicionar à equipe");

    private final ListView<String> listaGolpes = new ListView<>();
    private final ComboBox<Integer> comboSlot = new ComboBox<>();
    private final Button btnSelecionarGolpe = new Button("Selecionar golpe");

    public PokemonSearchView() {

        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        campoPesquisa.setPromptText("Digite o nome de um Pokémon...");

        listaPokemon.setPrefHeight(250);
        listaPokemon.setMaxWidth(400);

        areaDetalhes.setEditable(false);
        areaDetalhes.setWrapText(true);
        areaDetalhes.setPromptText(
                "Selecione um Pokémon para ver seus detalhes."
        );
        areaDetalhes.setPrefHeight(180);

        Label tituloGolpes = new Label("Golpes disponíveis");

        listaGolpes.setPrefHeight(150);
        listaGolpes.setMaxWidth(400);

        comboSlot.getItems().addAll(1, 2, 3, 4);
        comboSlot.setValue(1);
        comboSlot.setPromptText("Escolha uma posição");

        btnSelecionarGolpe.setDisable(true);

        setAlignment(Pos.CENTER);
        setSpacing(12);
        setPadding(new Insets(25));

        getChildren().addAll(
                titulo,
                campoPesquisa,
                listaPokemon,
                areaDetalhes,
                tituloGolpes,
                listaGolpes,
                comboSlot,
                btnSelecionarGolpe,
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

    public ListView<String> getListaGolpes() {
        return listaGolpes;
    }

    public ComboBox<Integer> getComboSlot() {
        return comboSlot;
    }

    public Button getBtnSelecionarGolpe() {
        return btnSelecionarGolpe;
    }
}
