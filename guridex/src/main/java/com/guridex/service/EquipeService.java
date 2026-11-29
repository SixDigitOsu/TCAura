
package com.guridex.service;

import com.guridex.dao.EquipeDAO;
import com.guridex.model.Equipe;

import java.sql.SQLException;
import java.util.ArrayList;

public class EquipeService {

    private final EquipeDAO equipeDAO = new EquipeDAO();

    public Equipe criarEquipe(int idUsuario) throws SQLException {

        if (idUsuario <= 0) {
            throw new IllegalArgumentException("Usuário inválido.");
        }

        return equipeDAO.criar(idUsuario);
    }

    public ArrayList<Equipe> listarEquipes(int idUsuario)
            throws SQLException {

        if (idUsuario <= 0) {
            throw new IllegalArgumentException("Usuário inválido.");
        }

        return equipeDAO.listarPorUsuario(idUsuario);
    }

    public void excluirEquipe(int idEquipe, int idUsuario)
            throws SQLException {

        if (idEquipe <= 0 || idUsuario <= 0) {
            throw new IllegalArgumentException("Identificação inválida.");
        }

        boolean excluida = equipeDAO.excluir(idEquipe, idUsuario);

        if (!excluida) {
            throw new IllegalArgumentException(
                    "Equipe não encontrada ou não pertence ao usuário."
            );
        }
    }
}

