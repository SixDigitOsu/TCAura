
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
}
