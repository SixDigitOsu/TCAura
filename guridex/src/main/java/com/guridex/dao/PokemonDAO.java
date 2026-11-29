
package com.guridex.dao;

import com.guridex.database.Conexao;
import com.guridex.model.Pokemon;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PokemonDAO {

    public Pokemon buscarPorId(int idPokemon) throws SQLException {

        String sql = "SELECT * FROM pokemon WHERE id_pokemon = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idPokemon);

            try (ResultSet resultado = stmt.executeQuery()) {

                if (resultado.next()) {
                    return mapearPokemon(resultado);
                }
            }
        }

        return null;
    }

    public ArrayList<Pokemon> listarTodos() throws SQLException {

        String sql = "SELECT * FROM pokemon ORDER BY nome";

        ArrayList<Pokemon> pokemons = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {
                pokemons.add(mapearPokemon(resultado));
            }
        }

        return pokemons;
    }

    private Pokemon mapearPokemon(ResultSet resultado)
            throws SQLException {

        Pokemon pokemon = new Pokemon();

        pokemon.setIdPokemon(resultado.getInt("id_pokemon"));
        pokemon.setNome(resultado.getString("nome"));
        pokemon.setStatus(resultado.getString("status"));
        pokemon.setIdTipo1(resultado.getInt("id_tipo1"));

        int idTipo2 = resultado.getInt("id_tipo2");

        pokemon.setIdTipo2(
                resultado.wasNull() ? null : idTipo2
        );

        pokemon.setHabilidade(resultado.getString("habilidade"));
        pokemon.setNature(resultado.getString("nature"));

        return pokemon;
    }
}
