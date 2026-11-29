
package com.guridex.dao;

import com.guridex.database.Conexao;
import com.guridex.model.EquipePokemon;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EquipePokemonDAO {

    public EquipePokemon adicionarPokemon(int idEquipe, int idPokemon)
            throws SQLException {

        String bloquearEquipe =
                "SELECT id_equipe FROM equipe WHERE id_equipe = ? FOR UPDATE";

        String consultarPokemon =
                "SELECT id_pokemon, posicao FROM equipe_pokemon WHERE id_equipe = ?";

        String inserir =
                "INSERT INTO equipe_pokemon (id_equipe, id_pokemon, posicao) VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar()) {

            conexao.setAutoCommit(false);

            try {
                try (PreparedStatement stmt = conexao.prepareStatement(bloquearEquipe)) {
                    stmt.setInt(1, idEquipe);

                    try (ResultSet resultado = stmt.executeQuery()) {
                        if (!resultado.next()) {
                            throw new SQLException("Equipe não encontrada.");
                        }
                    }
                }

                boolean[] posicoes = new boolean[7];

                try (PreparedStatement stmt = conexao.prepareStatement(consultarPokemon)) {
                    stmt.setInt(1, idEquipe);

                    try (ResultSet resultado = stmt.executeQuery()) {
                        while (resultado.next()) {

                            if (resultado.getInt("id_pokemon") == idPokemon) {
                                throw new SQLException(
                                        "Este Pokémon já está na equipe."
                                );
                            }

                            posicoes[resultado.getInt("posicao")] = true;
                        }
                    }
                }

                int posicao = 0;

                for (int i = 1; i <= 6; i++) {
                    if (!posicoes[i]) {
                        posicao = i;
                        break;
                    }
                }

                if (posicao == 0) {
                    throw new SQLException(
                            "A equipe já possui seis Pokémon."
                    );
                }

                try (PreparedStatement stmt = conexao.prepareStatement(inserir)) {
                    stmt.setInt(1, idEquipe);
                    stmt.setInt(2, idPokemon);
                    stmt.setInt(3, posicao);
                    stmt.executeUpdate();
                }

                conexao.commit();

                return new EquipePokemon(idEquipe, idPokemon, posicao);

            } catch (SQLException | RuntimeException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    public ArrayList<EquipePokemon> listarPorEquipe(int idEquipe)
            throws SQLException {

        String sql = "SELECT * FROM equipe_pokemon WHERE id_equipe = ? ORDER BY posicao";

        ArrayList<EquipePokemon> pokemons = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idEquipe);

            try (ResultSet resultado = stmt.executeQuery()) {

                while (resultado.next()) {

                    EquipePokemon pokemon = new EquipePokemon(
                            resultado.getInt("id_equipe"),
                            resultado.getInt("id_pokemon"),
                            resultado.getInt("posicao")
                    );

                    pokemons.add(pokemon);
                }
            }
        }

        return pokemons;
    }

    public boolean removerPokemon(int idEquipe, int idPokemon)
            throws SQLException {

        String sql = "DELETE FROM equipe_pokemon WHERE id_equipe = ? AND id_pokemon = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idEquipe);
            stmt.setInt(2, idPokemon);

            return stmt.executeUpdate() > 0;
        }
    }
}
