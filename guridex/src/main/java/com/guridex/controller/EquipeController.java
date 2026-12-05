
package com.guridex.controller;

import com.guridex.model.Equipe;
import com.guridex.model.Usuario;
import com.guridex.service.EquipeService;
import com.guridex.view.EquipePokemonView;
import com.guridex.view.EquipesView;
import com.guridex.view.PokemonSearchView;

import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.stage.Stage;

import com.guridex.service.AnaliseEquipeService;
import com.guridex.view.AnaliseEquipeView;

public class EquipeController {

    private final EquipesView view;
    private final Usuario usuario;
    private final Stage stage;
    private final EquipeService equipeService;
    private final AnaliseEquipeService analiseEquipeService = new AnaliseEquipeService();

    public EquipeController(
            EquipesView view, Usuario usuario, Stage stage) {

        this.view = view;
        this.usuario = usuario;
        this.stage = stage;
        this.equipeService = new EquipeService();

        configurarEventos();
        carregarEquipes();
    }

    private void configurarEventos() {
        view.getBtnCriar().setOnAction(event -> criarEquipe());
        view.getBtnExcluir().setOnAction(event -> excluirEquipe());
        view.getBtnVoltar().setOnAction(event -> voltar());
        view.getBtnAdicionarPokemon().setOnAction(event -> adicionarPokemon());
        view.getBtnGerenciarPokemon().setOnAction(event -> gerenciarPokemon());
        view.getBtnAnalisar().setOnAction(event -> analisarEquipe());
    }

    private void carregarEquipes() {
        try {
            var equipes = equipeService.listarEquipes(
                    usuario.getIdUsuario());

            view.getListaEquipes().setItems(
                    FXCollections.observableArrayList(equipes));

        } catch (Exception e) {
            view.mostrarMensagem("Erro ao carregar equipes: " + e.getMessage());
        }
    }

    private void criarEquipe() {
        try {
            equipeService.criarEquipe(usuario.getIdUsuario());
            carregarEquipes();
            view.mostrarMensagem("Equipe criada com sucesso!");

        } catch (Exception e) {
            view.mostrarMensagem("Erro ao criar equipe: " + e.getMessage());
        }
    }

    private void excluirEquipe() {
        Equipe equipe = view.getListaEquipes().getSelectionModel().getSelectedItem();

        if (equipe == null) {
            view.mostrarMensagem("Selecione uma equipe para excluir.");
            return;
        }

        try {
            equipeService.excluirEquipe(
                    equipe.getIdEquipe(),
                    usuario.getIdUsuario());

            carregarEquipes();
            view.mostrarMensagem("Equipe excluída com sucesso!");

        } catch (Exception e) {
            view.mostrarMensagem("Erro ao excluir equipe: " + e.getMessage());
        }
    }

    private void adicionarPokemon() {
        Equipe equipe = view.getListaEquipes()
                .getSelectionModel().getSelectedItem();

        if (equipe == null) {
            view.mostrarMensagem(
                    "Selecione uma equipe primeiro.");
            return;
        }

        PokemonSearchView pesquisaView = new PokemonSearchView();

        new PokemonSearchController(pesquisaView, usuario, stage, equipe);

        stage.setScene(new Scene(pesquisaView, 600, 500));
        stage.setTitle("Guridex - Adicionar Pokémon");
    }

    private void voltar() {
        PokemonSearchView pesquisaView = new PokemonSearchView();

        new PokemonSearchController(pesquisaView, usuario, stage);

        stage.setScene(new Scene(pesquisaView, 600, 500));
        stage.setTitle("Guridex - Pesquisa de Pokémon");
    }

    private void gerenciarPokemon() {
        Equipe equipe = view.getListaEquipes().getSelectionModel().getSelectedItem();

        if (equipe == null) {
            view.mostrarMensagem("Selecione uma equipe primeiro.");
            return;
        }

        EquipePokemonView pokemonView = new EquipePokemonView();

        new EquipePokemonController(
                pokemonView, equipe, usuario, stage);

        stage.setScene(new Scene(pokemonView, 600, 500));
        stage.setTitle("Guridex - Pokémon da equipe");
    }

    private void analisarEquipe() {

        Equipe equipe = view.getListaEquipes()
                .getSelectionModel().getSelectedItem();

        if (equipe == null) {
            view.mostrarMensagem("Selecione uma equipe primeiro.");
            return;
        }

        try {
            AnaliseEquipeView analiseView = new AnaliseEquipeView();

            String relatorio = analiseEquipeService.gerarRelatorio(equipe.getIdEquipe(),usuario.getIdUsuario());

            analiseView.mostrarRelatorio(relatorio);

            analiseView.getBtnVoltar().setOnAction(event -> {
                EquipesView equipesView = new EquipesView();

                new EquipeController(equipesView, usuario, stage);

                stage.setScene(new Scene(equipesView, 600, 500));
                stage.setTitle("Guridex - Minhas equipes");
            });

            stage.setScene(new Scene(analiseView, 650, 600));
            stage.setTitle("Guridex - Análise da equipe");

        } catch (Exception e) {
            view.mostrarMensagem("Erro ao analisar equipe: " + e.getMessage());
        }
    }
}
