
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

public void cadastrar(Pokemon pokemon) throws SQLException {

    String sql = """
            INSERT INTO pokemon
            (id_pokemon, nome, status, id_tipo1, id_tipo2, habilidade, nature)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            ON DUPLICATE KEY UPDATE nome = VALUES(nome)
            """;

    try (Connection conexao = Conexao.conectar();
         PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setInt(1, pokemon.getIdPokemon());
        stmt.setString(2, pokemon.getNome());
        stmt.setString(3, pokemon.getStatus());
        stmt.setInt(4, pokemon.getIdTipo1());

        if (pokemon.getIdTipo2() == null) {
            stmt.setNull(5, java.sql.Types.INTEGER);
        } else {
            stmt.setInt(5, pokemon.getIdTipo2());
        }

        stmt.setString(6, pokemon.getHabilidade());
        stmt.setString(7, pokemon.getNature());

        stmt.executeUpdate();
    }
}

}
