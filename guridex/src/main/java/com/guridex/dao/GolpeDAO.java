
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

        String sql = """
                SELECT g.*, t.nome AS nome_tipo, NULL AS slot
                FROM golpe g
                INNER JOIN tipo t ON g.id_tipo = t.id_tipo
                WHERE g.id_golpe = ?
                """;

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
                SELECT g.*, t.nome AS nome_tipo, pg.slot
                FROM golpe g
                INNER JOIN pokemon_golpe pg
                    ON g.id_golpe = pg.id_golpe
                INNER JOIN tipo t
                    ON g.id_tipo = t.id_tipo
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
        golpe.setNomeTipo(resultado.getString("nome_tipo"));
        golpe.setSlot(resultado.getInt("slot"));

        int dano = resultado.getInt("dano");
        golpe.setDano(resultado.wasNull() ? null : dano);

        golpe.setPp(resultado.getInt("pp"));
        golpe.setPrecisao(resultado.getBigDecimal("precisao"));
        golpe.setEfeito(resultado.getString("efeito"));

        return golpe;
    }

    
public void cadastrar(Golpe golpe) throws SQLException {

    String sql = """
            INSERT INTO golpe
                (id_golpe, nome, id_tipo, dano, pp, precisao, efeito)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            ON DUPLICATE KEY UPDATE
                nome = VALUES(nome),
                id_tipo = VALUES(id_tipo),
                dano = VALUES(dano),
                pp = VALUES(pp),
                precisao = VALUES(precisao),
                efeito = VALUES(efeito)
            """;

    try (Connection conexao = Conexao.conectar();
         PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setInt(1, golpe.getIdGolpe());
        stmt.setString(2, golpe.getNome());
        stmt.setInt(3, golpe.getIdTipo());

        if (golpe.getDano() == null) {
            stmt.setNull(4, java.sql.Types.INTEGER);
        } else {
            stmt.setInt(4, golpe.getDano());
        }

        stmt.setInt(5, golpe.getPp());

        if (golpe.getPrecisao() == null) {
            stmt.setNull(6, java.sql.Types.DECIMAL);
        } else {
            stmt.setBigDecimal(6, golpe.getPrecisao());
        }

        stmt.setString(7, golpe.getEfeito());

        stmt.executeUpdate();
    }
}

}
