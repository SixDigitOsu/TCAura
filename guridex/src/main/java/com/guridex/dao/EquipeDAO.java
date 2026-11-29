
package com.guridex.dao;

import com.guridex.database.Conexao;
import com.guridex.model.Equipe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class EquipeDAO {

    public Equipe criar(int idUsuario) throws SQLException {

        String sql = "INSERT INTO equipe (id_usuario) VALUES (?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, idUsuario);
            stmt.executeUpdate();

            try (ResultSet resultado = stmt.getGeneratedKeys()) {
                if (resultado.next()) {
                    int idEquipe = resultado.getInt(1);
                    return new Equipe(idEquipe, idUsuario);
                }
            }
        }

        throw new SQLException("Não foi possível criar a equipe.");
    }

    public ArrayList<Equipe> listarPorUsuario(int idUsuario)
            throws SQLException {

        String sql = "SELECT * FROM equipe WHERE id_usuario = ?";

        ArrayList<Equipe> equipes = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);

            try (ResultSet resultado = stmt.executeQuery()) {

                while (resultado.next()) {
                    Equipe equipe = new Equipe(
                            resultado.getInt("id_equipe"),
                            resultado.getInt("id_usuario")
                    );

                    equipes.add(equipe);
                }
            }
        }

        return equipes;
    }

    public boolean excluir(int idEquipe, int idUsuario)
            throws SQLException {

        String sql = "DELETE FROM equipe WHERE id_equipe = ? AND id_usuario = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idEquipe);
            stmt.setInt(2, idUsuario);

            return stmt.executeUpdate() > 0;
        }
    }
}
