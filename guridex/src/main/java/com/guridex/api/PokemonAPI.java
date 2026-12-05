
package com.guridex.api;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class PokemonAPI {

private static final String URL = "https://pokeapi.co/api/v2/pokemon/";

private static final String TYPE_URL = "https://pokeapi.co/api/v2/type/";

private static final String MOVE_URL = "https://pokeapi.co/api/v2/move/";

private final HttpClient cliente = HttpClient.newHttpClient();


public String buscarTipo(String tipo)
        throws IOException, InterruptedException {

    String tipoFormatado = URLEncoder.encode(
            tipo.trim().toLowerCase(),
            StandardCharsets.UTF_8
    ).replace("+", "%20");

    URI uri = URI.create(TYPE_URL + tipoFormatado);

    HttpRequest requisicao = HttpRequest.newBuilder()
            .uri(uri)
            .GET()
            .build();

    HttpResponse<String> resposta = cliente.send(
            requisicao,
            HttpResponse.BodyHandlers.ofString()
    );

    if (resposta.statusCode() != 200) {
        throw new IOException(
                "Erro ao consultar o tipo. Código: "
                + resposta.statusCode()
        );
    }

    return resposta.body();
}


public String listarNomesPokemon()
        throws IOException, InterruptedException {

    URI uri = URI.create(URL + "?limit=2000&offset=0");

    HttpRequest requisicao = HttpRequest.newBuilder()
            .uri(uri)
            .GET()
            .build();

    HttpResponse<String> resposta = cliente.send(
            requisicao,
            HttpResponse.BodyHandlers.ofString()
    );

    if (resposta.statusCode() != 200) {
        throw new IOException(
                "Erro ao carregar a lista de Pokémon. Código: "
                        + resposta.statusCode()
        );
    }

    return resposta.body();
}


    public String buscarPokemon(String nome)
            throws IOException, InterruptedException {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "Informe o nome de um Pokémon."
            );
        }

        String nomeFormatado = URLEncoder.encode(
                nome.trim().toLowerCase(),
                StandardCharsets.UTF_8
        ).replace("+", "%20");

        URI uri = URI.create(URL + nomeFormatado);

        HttpRequest requisicao = HttpRequest.newBuilder()
                .uri(uri)
                .GET()
                .build();

        HttpResponse<String> resposta = cliente.send(
                requisicao,
                HttpResponse.BodyHandlers.ofString()
        );

        if (resposta.statusCode() == 404) {
            return null;
        }

        if (resposta.statusCode() != 200) {
            throw new IOException(
                    "Erro ao consultar a PokéAPI. Código: "
                            + resposta.statusCode()
            );
        }

        return resposta.body();
    }

    public String buscarGolpe(int idGolpe)
        throws IOException, InterruptedException {

    if (idGolpe <= 0) {
        throw new IllegalArgumentException(
                "ID de golpe inválido."
        );
    }

    URI uri = URI.create(MOVE_URL + idGolpe);

    HttpRequest requisicao = HttpRequest.newBuilder()
            .uri(uri)
            .GET()
            .build();

    HttpResponse<String> resposta = cliente.send(
            requisicao,
            HttpResponse.BodyHandlers.ofString()
    );

    if (resposta.statusCode() == 404) {
        return null;
    }

    if (resposta.statusCode() != 200) {
        throw new IOException(
                "Erro ao consultar golpe. Código: "
                        + resposta.statusCode()
        );
    }

    return resposta.body();
}
}
