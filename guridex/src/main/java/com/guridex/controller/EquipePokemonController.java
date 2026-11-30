
package com.guridex.controller;

import com.guridex.dao.PokemonDAO;
import com.guridex.model.Equipe;
import com.guridex.model.EquipePokemon;
import com.guridex.model.Pokemon;
import com.guridex.model.Usuario;
import com.guridex.service.EquipePokemonService;
import com.guridex.view.EquipePokemonView;
import com.guridex.view.EquipesView;


import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ArrayList;

public class EquipePokemonController {

    private final EquipePokemonView view;
    private final Equipe equipe;
    private final Usuario usuario;
    private final Stage stage;

    private final EquipePokemonService equipePokemonService =
            new EquipePokemonService();

    private final PokemonDAO pokemonDAO = new PokemonDAO();

    private ArrayList<EquipePokemon> integrantes = new ArrayList<>();

    public EquipePokemonController(
            EquipePokemonView view,
            Equipe equipe,
            Usuario usuario,
            Stage stage) {

        this.view = view;
        this.equipe = equipe;
        this.usuario = usuario;
        this.stage = stage;

        configurarEventos();
        carregarPokemons();
    }

  private void configurarEventos() {
    view.getBtnRemover().setOnAction(event -> removerPokemon());
    view.getBtnVoltar().setOnAction(event -> voltar());
}

    private void carregarPokemons() {
        try {
            integrantes = equipePokemonService.listarPorEquipe(
                    equipe.getIdEquipe(),
                    usuario.getIdUsuario()
            );

            ArrayList<String> nomes = new ArrayList<>();

            for (EquipePokemon integrante : integrantes) {
                Pokemon pokemon = pokemonDAO.buscarPorId(
                        integrante.getIdPokemon()
                );

                if (pokemon != null) {
                    nomes.add(
                            integrante.getPosicao() + ". "
                            + pokemon.getNome()
                    );
                } else {
                    nomes.add(
                            integrante.getPosicao()
                            + ". Pokémon ID: "
                            + integrante.getIdPokemon()
                    );
                }
            }

            view.getListaPokemons().setItems(
                    FXCollections.observableArrayList(nomes)
            );

            if (nomes.isEmpty()) {
                view.mostrarMensagem("Esta equipe ainda não possui Pokémon.");
            } else {
                view.mostrarMensagem("");
            }

        } catch (Exception e) {
            view.mostrarMensagem(
                    "Erro ao carregar Pokémon: " + e.getMessage()
            );
        }
    }

    private void removerPokemon() {
        int indice = view.getListaPokemons()
                .getSelectionModel().getSelectedIndex();

        if (indice < 0) {
            view.mostrarMensagem("Selecione um Pokémon para remover.");
            return;
        }

        try {
            EquipePokemon integrante = integrantes.get(indice);

            equipePokemonService.removerPokemon(
                    equipe.getIdEquipe(),
                    integrante.getIdPokemon(),
                    usuario.getIdUsuario()
            );

            carregarPokemons();
            view.mostrarMensagem("Pokémon removido com sucesso!");

        } catch (Exception e) {
            view.mostrarMensagem(
                    "Erro ao remover Pokémon: " + e.getMessage()
            );
        }
    }

    private void voltar() {
        EquipesView equipesView = new EquipesView();

        new EquipeController(equipesView, usuario, stage);

        stage.setScene(new Scene(equipesView, 600, 500));
        stage.setTitle("Guridex - Minhas equipes");
    }
}
