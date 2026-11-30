
package com.guridex.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

public class EquipePokemonView extends VBox {

    private final Label titulo = new Label("Pokémon da equipe");
    private final ListView<String> listaPokemons = new ListView<>();

    private final Button btnRemover = new Button("Remover Pokémon");
    private final Button btnVoltar = new Button("Voltar");

    private final Label mensagem = new Label();

    public EquipePokemonView() {

        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        listaPokemons.setPrefHeight(300);
        listaPokemons.setMaxWidth(400);

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(25));

        getChildren().addAll(
                titulo,
                listaPokemons,
                btnRemover,
                btnVoltar,
                mensagem
        );
    }

    public ListView<String> getListaPokemons() {
        return listaPokemons;
    }

    public Button getBtnRemover() {
        return btnRemover;
    }

    public Button getBtnVoltar() {
        return btnVoltar;
    }

    public void mostrarMensagem(String texto) {
        mensagem.setText(texto);
    }
}
