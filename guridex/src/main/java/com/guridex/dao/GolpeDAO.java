
package com.guridex.dao;

import com.guridex.database.Conexao;
import com.guridex.model.Golpe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class GolpeDAO {

    public Golpe buscarPorId(int idGolpe) throws SQLException {

        String sql = "SELECT * FROM golpe WHERE id_golpe = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idGolpe);

            try (ResultSet resultado = stmt.executeQuery()) {

                if (resultado.next()) {
                    return mapearGolpe(resultado);
                }
            }
        }

        return null;
    }

    public ArrayList<Golpe> listarPorPokemon(int idPokemon)
            throws SQLException {

        String sql = """
                SELECT g.*
                FROM golpe g
                INNER JOIN pokemon_golpe pg
                    ON g.id_golpe = pg.id_golpe
                WHERE pg.id_pokemon = ?
                ORDER BY pg.slot
                """;

        ArrayList<Golpe> golpes = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idPokemon);

            try (ResultSet resultado = stmt.executeQuery()) {

                while (resultado.next()) {
                    golpes.add(mapearGolpe(resultado));
                }
            }
        }

        return golpes;
    }

    private Golpe mapearGolpe(ResultSet resultado)
            throws SQLException {

        Golpe golpe = new Golpe();

        golpe.setIdGolpe(resultado.getInt("id_golpe"));
        golpe.setNome(resultado.getString("nome"));
        golpe.setIdTipo(resultado.getInt("id_tipo"));

        int dano = resultado.getInt("dano");
        golpe.setDano(resultado.wasNull() ? null : dano);

        golpe.setPp(resultado.getInt("pp"));
        golpe.setPrecisao(resultado.getBigDecimal("precisao"));
        golpe.setEfeito(resultado.getString("efeito"));

        return golpe;
    }
}
