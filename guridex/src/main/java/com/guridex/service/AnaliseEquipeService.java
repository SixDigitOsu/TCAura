
package com.guridex.service;

import com.guridex.dao.PokemonDAO;
import com.guridex.dao.TipoDAO;
import com.guridex.model.EquipePokemon;
import com.guridex.model.Pokemon;
import com.guridex.model.Tipo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AnaliseEquipeService {

    private final EquipePokemonService equipePokemonService =
            new EquipePokemonService();

    private final PokemonDAO pokemonDAO = new PokemonDAO();
    private final TipoDAO tipoDAO = new TipoDAO();
    private final AnaliseTipoService analiseTipoService =
            new AnaliseTipoService();

    public String gerarRelatorio(int idEquipe, int idUsuario)
            throws Exception {

        List<EquipePokemon> integrantes =
                equipePokemonService.listarPorEquipe(idEquipe, idUsuario);

        if (integrantes.isEmpty()) {
            return "Esta equipe ainda não possui Pokémon.";
        }

        Map<String, List<String>> vantagens = new LinkedHashMap<>();
        Map<String, List<String>> fraquezas = new LinkedHashMap<>();
        Map<String, List<String>> resistencias = new LinkedHashMap<>();
        Map<String, List<String>> imunidades = new LinkedHashMap<>();

        StringBuilder relatorio = new StringBuilder();

        relatorio.append("===== ANÁLISE DA EQUIPE =====\n");
        relatorio.append("Quantidade de Pokémon: ")
                .append(integrantes.size())
                .append("\n\n");

        for (EquipePokemon integrante : integrantes) {

            Pokemon pokemon =
                    pokemonDAO.buscarPorId(integrante.getIdPokemon());

            if (pokemon == null) {
                continue;
            }

            Tipo tipo1 = tipoDAO.buscarPorId(pokemon.getIdTipo1());

            if (tipo1 == null) {
                continue;
            }

            List<String> tiposPokemon = new java.util.ArrayList<>();
            tiposPokemon.add(tipo1.getNome());

            if (pokemon.getIdTipo2() != null) {
                Tipo tipo2 = tipoDAO.buscarPorId(pokemon.getIdTipo2());

                if (tipo2 != null) {
                    tiposPokemon.add(tipo2.getNome());
                }
            }

            relatorio.append("===== ")
                    .append(pokemon.getNome().toUpperCase())
                    .append(" =====\n");

            relatorio.append("Tipos: ")
                    .append(String.join(" / ", tiposPokemon))
                    .append("\n");

            // Análise ofensiva de cada tipo separadamente.
            Map<String, Double> ofensivaPokemon =
                    new LinkedHashMap<>();

            for (String tipo : tiposPokemon) {
                Map<String, Double> resultado =
                        analiseTipoService.analisarOfensiva(
                                List.of(tipo)
                        );

                resultado.forEach((alvo, valor) ->
                    ofensivaPokemon.merge(
                            alvo, valor, Math::max
                    )
                );
            }

            ofensivaPokemon.forEach((tipo, valor) -> {
                if (valor >= 2.0) {
                    adicionar(vantagens, tipo, pokemon.getNome());
                }
            });

            // Análise defensiva considerando os dois tipos.
            Map<String, Double> defensiva =
                    analiseTipoService.analisarDefensiva(tiposPokemon);

            defensiva.forEach((tipo, valor) -> {
                if (valor > 1.0) {
                    adicionar(fraquezas, tipo, pokemon.getNome());
                } else if (valor == 0.0) {
                    adicionar(imunidades, tipo, pokemon.getNome());
                } else if (valor < 1.0) {
                    adicionar(resistencias, tipo, pokemon.getNome());
                }
            });

            relatorio.append("Análise defensiva concluída.\n\n");
        }

        adicionarSecao(
                relatorio,
                "VANTAGENS OFENSIVAS",
                vantagens
        );

        adicionarSecao(
                relatorio,
                "FRAQUEZAS DA EQUIPE",
                fraquezas
        );

        adicionarSecao(
                relatorio,
                "RESISTÊNCIAS DA EQUIPE",
                resistencias
        );

        adicionarSecao(
                relatorio,
                "IMUNIDADES DA EQUIPE",
                imunidades
        );

        return relatorio.toString();
    }

    private void adicionar(
            Map<String, List<String>> mapa,
            String tipo,
            String nomePokemon) {

        List<String> pokemons =
                mapa.computeIfAbsent(tipo, chave ->
                        new java.util.ArrayList<>());

        if (!pokemons.contains(nomePokemon)) {
            pokemons.add(nomePokemon);
        }
    }

    private void adicionarSecao(
            StringBuilder relatorio,
            String titulo,
            Map<String, List<String>> dados) {

        relatorio.append("\n===== ")
                .append(titulo)
                .append(" =====\n");

        if (dados.isEmpty()) {
            relatorio.append("Nenhum resultado encontrado.\n");
            return;
        }

        dados.forEach((tipo, pokemons) -> {
            relatorio.append(tipo)
                    .append(" (")
                    .append(pokemons.size())
                    .append(" Pokémon):\n");

            for (String pokemon : pokemons) {
                relatorio.append("- ")
                        .append(pokemon)
                        .append("\n");
            }
        });
    }
}
