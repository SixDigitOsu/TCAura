
package com.guridex.dao;

import com.guridex.database.Conexao;
import com.guridex.model.PokemonGolpe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PokemonGolpeDAO {

    public PokemonGolpe adicionarGolpe(
            int idPokemon, int idGolpe, int slot
    ) throws SQLException {

        if (slot < 1 || slot > 4) {
            throw new IllegalArgumentException(
                    "O slot deve estar entre 1 e 4."
            );
        }

        String sql = """
                INSERT INTO pokemon_golpe (id_pokemon, slot, id_golpe)
                VALUES (?, ?, ?)
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idPokemon);
            stmt.setInt(2, slot);
            stmt.setInt(3, idGolpe);

            stmt.executeUpdate();

            return new PokemonGolpe(idPokemon, slot, idGolpe);
        }
    }

    public ArrayList<PokemonGolpe> listarPorPokemon(int idPokemon)
            throws SQLException {

        String sql = """
                SELECT * FROM pokemon_golpe
                WHERE id_pokemon = ?
                ORDER BY slot
                """;

        ArrayList<PokemonGolpe> golpes = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idPokemon);

            try (ResultSet resultado = stmt.executeQuery()) {

                while (resultado.next()) {

                    PokemonGolpe pokemonGolpe = new PokemonGolpe(
                            resultado.getInt("id_pokemon"),
                            resultado.getInt("slot"),
                            resultado.getInt("id_golpe")
                    );

                    golpes.add(pokemonGolpe);
                }
            }
        }

        return golpes;
    }

    public boolean removerGolpe(int idPokemon, int slot)
            throws SQLException {

        String sql = """
                DELETE FROM pokemon_golpe
                WHERE id_pokemon = ? AND slot = ?
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idPokemon);
            stmt.setInt(2, slot);

            return stmt.executeUpdate() > 0;
        }
    }

    public void selecionarGolpe(
        int idPokemon, int idGolpe, int slot
) throws SQLException {

    if (slot < 1 || slot > 4) {
        throw new IllegalArgumentException(
                "O slot deve estar entre 1 e 4."
        );
    }

    String sql = """
            INSERT INTO pokemon_golpe (id_pokemon, slot, id_golpe)
            VALUES (?, ?, ?)
            ON DUPLICATE KEY UPDATE id_golpe = VALUES(id_golpe)
            """;

    try (Connection conexao = Conexao.conectar();
         PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setInt(1, idPokemon);
        stmt.setInt(2, slot);
        stmt.setInt(3, idGolpe);

        stmt.executeUpdate();
    }
}


}
