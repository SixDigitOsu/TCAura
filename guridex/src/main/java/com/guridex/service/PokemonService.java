
package com.guridex.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.guridex.api.PokemonAPI;
import com.guridex.dao.PokemonDAO;
import com.guridex.dao.TipoDAO;
import com.guridex.model.Pokemon;

import java.sql.SQLException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PokemonService {

    private final PokemonAPI pokemonAPI = new PokemonAPI();
    private final ObjectMapper mapper = new ObjectMapper();
    private final PokemonDAO pokemonDAO = new PokemonDAO();
    private final TipoDAO tipoDAO = new TipoDAO();

    private List<String> nomesPokemon;

    public List<String> listarNomes(String termo)
            throws IOException, InterruptedException {

        if (nomesPokemon == null) {
            carregarNomes();
        }

        if (termo == null || termo.isBlank()) {
            return nomesPokemon;
        }

        String pesquisa = termo.trim().toLowerCase();

        return nomesPokemon.stream()
                .filter(nome -> nome.contains(pesquisa))
                .toList();
    }

    private synchronized void carregarNomes()
            throws IOException, InterruptedException {

        if (nomesPokemon != null) {
            return;
        }

        String json = pokemonAPI.listarNomesPokemon();

        JsonNode raiz = mapper.readTree(json);
        JsonNode resultados = raiz.get("results");

        List<String> nomes = new ArrayList<>();

        for (JsonNode pokemon : resultados) {
            nomes.add(pokemon.get("name").asText());
        }

        nomesPokemon = List.copyOf(nomes);
    }

    public String buscarDadosPokemon(String nome)
            throws IOException, InterruptedException {

        return pokemonAPI.buscarPokemon(nome);
    }


public Pokemon cadastrarNoBanco(String nome)
        throws IOException, InterruptedException, SQLException {

    String json = pokemonAPI.buscarPokemon(nome);

    if (json == null) {
        throw new IllegalArgumentException("Pokémon não encontrado.");
    }

    JsonNode dados = mapper.readTree(json);

    int idPokemon = dados.get("id").asInt();
    String nomePokemon = dados.get("name").asText();

    JsonNode tipos = dados.get("types");

    int idTipo1 = tipoDAO.buscarOuCriar(
            tipos.get(0).get("type").get("name").asText()
    );

    Integer idTipo2 = null;

    if (tipos.size() > 1) {
        idTipo2 = tipoDAO.buscarOuCriar(
                tipos.get(1).get("type").get("name").asText()
        );
    }

    String habilidade = dados.get("abilities")
            .get(0).get("ability").get("name").asText();

    var status = mapper.createObjectNode();

    for (JsonNode atributo : dados.get("stats")) {
        String nomeAtributo = atributo.get("stat").get("name").asText();
        int valor = atributo.get("base_stat").asInt();

        status.put(nomeAtributo, valor);
    }

    Pokemon pokemon = new Pokemon(
            idPokemon,
            nomePokemon,
            mapper.writeValueAsString(status),
            idTipo1,
            idTipo2,
            habilidade,
            null
    );

    pokemonDAO.cadastrar(pokemon);

    return pokemon;
}

}
