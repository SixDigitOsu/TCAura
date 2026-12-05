
package com.guridex.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.guridex.model.Equipe;
import com.guridex.model.Pokemon;
import com.guridex.model.Usuario;
import com.guridex.model.Golpe;

import com.guridex.service.PokemonService;
import com.guridex.service.EquipePokemonService;
import com.guridex.service.AnaliseTipoService;

import com.guridex.view.PokemonSearchView;
import com.guridex.view.EquipesView;

import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class PokemonSearchController {

    private final PokemonSearchView view;
    private final PokemonService pokemonService;
    private final EquipePokemonService equipePokemonService;
    private final Usuario usuario;
    private final Equipe equipe;
    private final ObjectMapper mapper = new ObjectMapper();
    private final Stage stage;
    private final AnaliseTipoService analiseTipoService = new AnaliseTipoService();

    private List<Golpe> golpesDisponiveis = new ArrayList<>();
    private int idPokemonSelecionado = -1;
    private String nomePokemonSelecionado;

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
        configurarBotaoSelecionarGolpe();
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

            if (json == null) {
                throw new IllegalArgumentException("Pokémon não encontrado.");
            }

            JsonNode pokemon = mapper.readTree(json);

            idPokemonSelecionado = pokemon.get("id").asInt();
            nomePokemonSelecionado = nome;

            golpesDisponiveis = pokemonService.listarGolpesDisponiveis(
                    idPokemonSelecionado
            );

            view.getListaGolpes().setItems(
                    FXCollections.observableArrayList(
                            golpesDisponiveis.stream()
                                    .map(Golpe::getNome)
                                    .toList()
                    )
            );

            view.getListaGolpes().getSelectionModel().clearSelection();
            view.getComboSlot().getSelectionModel().clearSelection();

            view.getBtnSelecionarGolpe().setDisable(
                    golpesDisponiveis.isEmpty()
            );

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

            List<String> tiposPokemon = new ArrayList<>();

            for (JsonNode tipo : pokemon.get("types")) {
                String nomeTipo = tipo.get("type").get("name").asText();
                tiposPokemon.add(nomeTipo);
                detalhes.append("- ").append(nomeTipo).append("\n");
            }

            detalhes.append("\nHabilidades:\n");

            for (JsonNode habilidade : pokemon.get("abilities")) {
                detalhes.append("- ")
                        .append(habilidade.get("ability").get("name").asText())
                        .append("\n");
            }

            Map<String, Double> ofensiva =
                    analiseTipoService.analisarOfensiva(tiposPokemon);

            Map<String, Double> defensiva =
                    analiseTipoService.analisarDefensiva(tiposPokemon);

            detalhes.append("\n===== ANÁLISE OFENSIVA =====\n");
            detalhes.append("Vantagens contra:\n");

            ofensiva.forEach((tipo, valor) -> {
                if (valor >= 2.0) {
                    detalhes.append("- ").append(tipo)
                            .append(" (").append(valor).append("x)\n");
                }
            });

            detalhes.append("\n===== ANÁLISE DEFENSIVA =====\n");
            detalhes.append("Fraquezas:\n");

            defensiva.forEach((tipo, valor) -> {
                if (valor > 1.0) {
                    detalhes.append("- ").append(tipo)
                            .append(" (").append(valor).append("x)\n");
                }
            });

            detalhes.append("\nResistências:\n");

            defensiva.forEach((tipo, valor) -> {
                if (valor > 0.0 && valor < 1.0) {
                    detalhes.append("- ").append(tipo)
                            .append(" (").append(valor).append("x)\n");
                }
            });

            detalhes.append("\nImunidades:\n");

            defensiva.forEach((tipo, valor) -> {
                if (valor == 0.0) {
                    detalhes.append("- ").append(tipo).append("\n");
                }
            });

            detalhes.append("\n===== GOLPES SELECIONADOS =====\n");

            List<Golpe> golpesSelecionados =
                    pokemonService.listarGolpesSelecionados(
                            idPokemonSelecionado
                    );

            if (golpesSelecionados.isEmpty()) {
                detalhes.append("Nenhum golpe selecionado.\n");
            }

            for (Golpe golpe : golpesSelecionados) {

                detalhes.append("\nSlot: ")
                        .append(golpe.getSlot())
                        .append("\n");

                detalhes.append("Nome: ")
                        .append(golpe.getNome())
                        .append("\n");

                detalhes.append("Tipo: ")
                        .append(golpe.getNomeTipo() == null
                                ? "Não informado"
                                : golpe.getNomeTipo())
                        .append("\n");

                detalhes.append("Dano: ")
                        .append(golpe.getDano() == null
                                ? "Não possui"
                                : golpe.getDano())
                        .append("\n");

                detalhes.append("PP: ")
                        .append(golpe.getPp())
                        .append("\n");

                detalhes.append("Precisão: ")
                        .append(golpe.getPrecisao() == null
                                ? "Não definida"
                                : golpe.getPrecisao() + "%")
                        .append("\n");

                detalhes.append("Efeito: ")
                        .append(golpe.getEfeito() == null
                                || golpe.getEfeito().isBlank()
                                ? "Nenhum efeito informado"
                                : golpe.getEfeito())
                        .append("\n");
            }

            view.getAreaDetalhes().setText(detalhes.toString());

        } catch (Exception e) {
            view.getBtnSelecionarGolpe().setDisable(true);

            view.getAreaDetalhes().setText(
                    "Não foi possível carregar os dados do Pokémon:\n"
                    + e.getMessage()
            );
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

    private void configurarBotaoSelecionarGolpe() {
        view.getBtnSelecionarGolpe().setDisable(true);

        view.getBtnSelecionarGolpe().setOnAction(event -> {

            int indice = view.getListaGolpes()
                    .getSelectionModel().getSelectedIndex();

            if (idPokemonSelecionado == -1
                    || indice < 0
                    || indice >= golpesDisponiveis.size()) {

                view.getAreaDetalhes().setText(
                        "Selecione um Pokémon e um golpe."
                );
                return;
            }

            Integer slot = view.getComboSlot().getValue();

            if (slot == null) {
                view.getAreaDetalhes().setText(
                        "Selecione uma posição para o golpe."
                );
                return;
            }

            Golpe golpe = golpesDisponiveis.get(indice);

            try {
                pokemonService.cadastrarNoBanco(nomePokemonSelecionado);

                pokemonService.cadastrarGolpe(golpe.getIdGolpe());

                pokemonService.selecionarGolpe(
                        idPokemonSelecionado,
                        golpe.getIdGolpe(),
                        slot
                );

                mostrarDetalhes(nomePokemonSelecionado);

                view.getAreaDetalhes().appendText(
                        "\nGolpe " + golpe.getNome()
                        + " salvo no slot " + slot + "!"
                );

            } catch (Exception e) {
                view.getAreaDetalhes().setText(
                        "Erro ao selecionar golpe:\n"
                        + e.getMessage()
                );
            }
        });
    }
}
