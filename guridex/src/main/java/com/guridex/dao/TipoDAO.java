
package com.guridex.dao;

import com.guridex.database.Conexao;
import com.guridex.model.Tipo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TipoDAO {

    public Tipo buscarPorId(int idTipo) throws SQLException {

        String sql = "SELECT * FROM tipo WHERE id_tipo = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idTipo);

            try (ResultSet resultado = stmt.executeQuery()) {

                if (resultado.next()) {
                    return new Tipo(
                            resultado.getInt("id_tipo"),
                            resultado.getString("nome")
                    );
                }
            }
        }

        return null;
    }

    public ArrayList<Tipo> listarTodos() throws SQLException {

        String sql = "SELECT * FROM tipo ORDER BY nome";

        ArrayList<Tipo> tipos = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Tipo tipo = new Tipo(
                        resultado.getInt("id_tipo"),
                        resultado.getString("nome")
                );

                tipos.add(tipo);
            }
        }

        return tipos;
    }


public Tipo buscarPorNome(String nome) throws SQLException {

    String sql = "SELECT * FROM tipo WHERE nome = ?";

    try (Connection conexao = Conexao.conectar();
         PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setString(1, nome);

        try (ResultSet resultado = stmt.executeQuery()) {
            if (resultado.next()) {
                return new Tipo(
                        resultado.getInt("id_tipo"),
                        resultado.getString("nome")
                );
            }
        }
    }

    return null;
}

public int buscarOuCriar(String nome) throws SQLException {

    String sql = """
            INSERT INTO tipo (nome)
            VALUES (?)
            ON DUPLICATE KEY UPDATE id_tipo = LAST_INSERT_ID(id_tipo)
            """;

    try (Connection conexao = Conexao.conectar();
         PreparedStatement stmt = conexao.prepareStatement(
                 sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

        stmt.setString(1, nome);
        stmt.executeUpdate();

        try (ResultSet resultado = stmt.getGeneratedKeys()) {
            if (resultado.next()) {
                return resultado.getInt(1);
            }
        }
    }

    throw new SQLException("Não foi possível obter o ID do tipo.");
}

}
