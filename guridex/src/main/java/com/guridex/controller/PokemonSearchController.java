
package com.guridex.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.guridex.model.Equipe;
import com.guridex.model.Pokemon;
import com.guridex.model.Usuario;

import com.guridex.service.PokemonService;
import com.guridex.service.EquipePokemonService;

import com.guridex.view.PokemonSearchView;
import com.guridex.view.EquipesView;

import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PokemonSearchController {

    private final PokemonSearchView view;
    private final PokemonService pokemonService;
    private final EquipePokemonService equipePokemonService;
    private final Usuario usuario;
    private final Equipe equipe;
    private final ObjectMapper mapper = new ObjectMapper();
    private final Stage stage;

    public PokemonSearchController(
            PokemonSearchView view, Usuario usuario, Stage stage) {
        this(view, usuario, stage, null);
    }

    public PokemonSearchController(
            PokemonSearchView view,
            Usuario usuario,
            Stage stage,
            Equipe equipe) {

        this.view = view;
        this.usuario = usuario;
        this.stage = stage;
        this.equipe = equipe;

        this.pokemonService = new PokemonService();
        this.equipePokemonService = new EquipePokemonService();

        configurarPesquisa();
        configurarSelecao();
        configurarBotaoEquipes();
        configurarBotaoAdicionar();
    }

    private void configurarBotaoEquipes() {
        view.getBtnEquipes().setOnAction(event -> {
            EquipesView equipesView = new EquipesView();

            new EquipeController(equipesView, usuario, stage);

            stage.setScene(new Scene(equipesView, 600, 500));
            stage.setTitle("Guridex - Minhas equipes");
        });
    }

    private void configurarPesquisa() {
        view.getCampoPesquisa().textProperty().addListener(
                (observable, antigoValor, novoValor) -> pesquisar(novoValor));
    }

    private void pesquisar(String termo) {
        try {
            var resultados = pokemonService.listarNomes(termo);

            view.getListaPokemon().setItems(
                    FXCollections.observableArrayList(resultados));

        } catch (Exception e) {
            view.getListaPokemon().getItems().clear();
        }
    }

    private void configurarSelecao() {
        view.getListaPokemon().getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, antigo, selecionado) -> {
                    if (selecionado != null) {
                        mostrarDetalhes(selecionado);
                    }
                });
    }

    private void mostrarDetalhes(String nome) {
        try {
            String json = pokemonService.buscarDadosPokemon(nome);
            JsonNode pokemon = mapper.readTree(json);

            StringBuilder detalhes = new StringBuilder();

            detalhes.append("Nome: ")
                    .append(pokemon.get("name").asText())
                    .append("\n");

            detalhes.append("Altura: ")
                    .append(pokemon.get("height").asDouble() / 10)
                    .append(" m\n");

            detalhes.append("Peso: ")
                    .append(pokemon.get("weight").asDouble() / 10)
                    .append(" kg\n");

            detalhes.append("\nTipos:\n");

            for (JsonNode tipo : pokemon.get("types")) {
                detalhes.append("- ")
                        .append(tipo.get("type").get("name").asText())
                        .append("\n");
            }

            detalhes.append("\nHabilidades:\n");

            for (JsonNode habilidade : pokemon.get("abilities")) {
                detalhes.append("- ")
                        .append(habilidade.get("ability").get("name").asText())
                        .append("\n");
            }

            view.getAreaDetalhes().setText(detalhes.toString());

        } catch (Exception e) {
            view.getAreaDetalhes().setText(
                    "Não foi possível carregar os dados do Pokémon.");
        }
    }

    private void configurarBotaoAdicionar() {
        view.getBtnAdicionarEquipe().setVisible(equipe != null);
        view.getBtnAdicionarEquipe().setManaged(equipe != null);

        view.getBtnAdicionarEquipe().setOnAction(event -> {
            if (equipe == null) {
                return;
            }

            String nome = view.getListaPokemon()
                    .getSelectionModel().getSelectedItem();

            if (nome == null) {
                view.getAreaDetalhes().setText(
                        "Selecione um Pokémon primeiro.");
                return;
            }

            try {
                Pokemon pokemon = pokemonService.cadastrarNoBanco(nome);

                equipePokemonService.adicionarPokemon(
                        equipe.getIdEquipe(),
                        pokemon.getIdPokemon(),
                        usuario.getIdUsuario()
                );

                view.getAreaDetalhes().setText(
                        pokemon.getNome() + " foi adicionado à equipe!");

            } catch (Exception e) {
                view.getAreaDetalhes().setText(
                        "Não foi possível adicionar o Pokémon:\n"
                        + e.getMessage());
            }
        });
    }
}
