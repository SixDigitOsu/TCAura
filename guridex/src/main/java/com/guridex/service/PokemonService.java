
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

import com.guridex.dao.GolpeDAO;
import com.guridex.model.Golpe;
import java.math.BigDecimal;

import com.guridex.dao.PokemonGolpeDAO;



public class PokemonService {

    private final PokemonAPI pokemonAPI = new PokemonAPI();
    private final ObjectMapper mapper = new ObjectMapper();
    private final PokemonDAO pokemonDAO = new PokemonDAO();
    private final TipoDAO tipoDAO = new TipoDAO();
    private final GolpeDAO golpeDAO = new GolpeDAO();
    private final PokemonGolpeDAO pokemonGolpeDAO = new PokemonGolpeDAO();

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


public List<Golpe> listarGolpesDisponiveis(int idPokemon)
        throws IOException, InterruptedException {

    String jsonPokemon = pokemonAPI.buscarPokemon(
            String.valueOf(idPokemon)
    );

    if (jsonPokemon == null) {
        throw new IllegalArgumentException("Pokémon não encontrado.");
    }

    JsonNode dadosPokemon = mapper.readTree(jsonPokemon);
    JsonNode movimentos = dadosPokemon.get("moves");

    List<Golpe> golpes = new ArrayList<>();

    for (JsonNode movimento : movimentos) {

        JsonNode dadosMovimento = movimento.get("move");

        String nome = dadosMovimento.get("name").asText();
        String url = dadosMovimento.get("url").asText();

        int idGolpe = Integer.parseInt(
                url.replaceAll(".*/move/(\\d+)/?$", "$1")
        );

        Golpe golpe = new Golpe();
        golpe.setIdGolpe(idGolpe);
        golpe.setNome(nome);

        golpes.add(golpe);
    }

    return golpes;
}

public Golpe cadastrarGolpe(int idGolpe)
        throws IOException, InterruptedException, SQLException {

    String json = pokemonAPI.buscarGolpe(idGolpe);

    if (json == null) {
        throw new IllegalArgumentException("Golpe não encontrado.");
    }

    JsonNode dados = mapper.readTree(json);

    String nome = dados.get("name").asText();

    int idTipo = tipoDAO.buscarOuCriar(
            dados.get("type").get("name").asText()
    );

    JsonNode poder = dados.get("power");

    Integer dano = poder == null || poder.isNull()
            ? null : poder.asInt();

    int pp = dados.get("pp").asInt();

    JsonNode precisaoNode = dados.get("accuracy");

    BigDecimal precisao = precisaoNode == null
            || precisaoNode.isNull()
            ? null
            : BigDecimal.valueOf(precisaoNode.asDouble());

    String efeito = "";

    for (JsonNode entrada : dados.get("effect_entries")) {
        if ("en".equals(
                entrada.get("language").get("name").asText())) {

            efeito = entrada.get("short_effect").asText();
            break;
        }
    }

    Golpe golpe = new Golpe(
            idGolpe,
            nome,
            idTipo,
            dano,
            pp,
            precisao,
            efeito
    );

    golpeDAO.cadastrar(golpe);

    return golpe;
}


public void selecionarGolpe(
        int idPokemon, int idGolpe, int slot
) throws SQLException {

    pokemonGolpeDAO.selecionarGolpe(
            idPokemon, idGolpe, slot
    );
}

public List<Golpe> listarGolpesSelecionados(int idPokemon)
        throws SQLException {

    return golpeDAO.listarPorPokemon(idPokemon);
}

}
