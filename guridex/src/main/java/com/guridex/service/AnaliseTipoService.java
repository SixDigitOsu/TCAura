
package com.guridex.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.guridex.api.PokemonAPI;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AnaliseTipoService {

    private final PokemonAPI pokemonAPI = new PokemonAPI();
    private final ObjectMapper mapper = new ObjectMapper();

    private final Map<String, JsonNode> cacheTipos = new LinkedHashMap<>();

    private static final List<String> TIPOS = List.of(
        "normal", "fire", "water", "electric",
        "grass", "ice", "fighting", "poison",
        "ground", "flying", "psychic", "bug",
        "rock", "ghost", "dragon", "dark",
        "steel", "fairy"
    );

    public Map<String, Double> analisarOfensiva(
            List<String> tiposPokemon) throws Exception {

        Map<String, Double> resultados = new LinkedHashMap<>();

        for (String tipoAlvo : TIPOS) {
            double multiplicador = 1.0;

            for (String tipoPokemon : tiposPokemon) {
                JsonNode dados = buscarDadosTipo(tipoPokemon);

                multiplicador *= calcularMultiplicador(
                    dados.get("damage_relations"),
                    tipoAlvo
                );
            }

            resultados.put(tipoAlvo, multiplicador);
        }

        return resultados;
    }

    public Map<String, Double> analisarDefensiva(
            List<String> tiposPokemon) throws Exception {

        Map<String, Double> resultados = new LinkedHashMap<>();

        for (String tipoAtacante : TIPOS) {
            JsonNode dados = buscarDadosTipo(tipoAtacante);
            double multiplicador = 1.0;

            for (String tipoPokemon : tiposPokemon) {
                multiplicador *= calcularMultiplicador(
                    dados.get("damage_relations"),
                    tipoPokemon
                );
            }

            resultados.put(tipoAtacante, multiplicador);
        }

        return resultados;
    }

    private JsonNode buscarDadosTipo(String tipo) throws Exception {

        if (!cacheTipos.containsKey(tipo)) {
            String json = pokemonAPI.buscarTipo(tipo);
            cacheTipos.put(tipo, mapper.readTree(json));
        }

        return cacheTipos.get(tipo);
    }

    private double calcularMultiplicador(
            JsonNode relacoes, String tipoAlvo) {

        if (contemTipo(relacoes.get("double_damage_to"), tipoAlvo)) {
            return 2.0;
        }

        if (contemTipo(relacoes.get("half_damage_to"), tipoAlvo)) {
            return 0.5;
        }

        if (contemTipo(relacoes.get("no_damage_to"), tipoAlvo)) {
            return 0.0;
        }

        return 1.0;
    }

    private boolean contemTipo(JsonNode lista, String nome) {

        if (lista == null) return false;

        for (JsonNode tipo : lista) {
            if (tipo.get("name").asText().equals(nome)) {
                return true;
            }
        }

        return false;
    }
}
