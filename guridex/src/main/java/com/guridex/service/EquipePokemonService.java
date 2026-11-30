
package com.guridex.service;

import com.guridex.dao.EquipeDAO;
import com.guridex.dao.EquipePokemonDAO;
import com.guridex.model.EquipePokemon;

import java.sql.SQLException;
import java.util.ArrayList;

public class EquipePokemonService {

    private final EquipePokemonDAO equipePokemonDAO =
            new EquipePokemonDAO();

    private final EquipeDAO equipeDAO = new EquipeDAO();

    public EquipePokemon adicionarPokemon(
            int idEquipe, int idPokemon, int idUsuario)
            throws SQLException {

        verificarEquipe(idEquipe, idUsuario);

        if (idPokemon <= 0) {
            throw new IllegalArgumentException("Pokémon inválido.");
        }

        return equipePokemonDAO.adicionarPokemon(idEquipe, idPokemon);
    }

    public ArrayList<EquipePokemon> listarPorEquipe(
            int idEquipe, int idUsuario) throws SQLException {

        verificarEquipe(idEquipe, idUsuario);

        return equipePokemonDAO.listarPorEquipe(idEquipe);
    }

    public void removerPokemon(
            int idEquipe, int idPokemon, int idUsuario)
            throws SQLException {

        verificarEquipe(idEquipe, idUsuario);

        boolean removido = equipePokemonDAO.removerPokemon(
                idEquipe, idPokemon);

        if (!removido) {
            throw new IllegalArgumentException(
                    "Pokémon não encontrado na equipe.");
        }
    }

    private void verificarEquipe(int idEquipe, int idUsuario)
            throws SQLException {

        if (idEquipe <= 0 || idUsuario <= 0) {
            throw new IllegalArgumentException(
                    "Identificação inválida.");
        }

        boolean pertenceAoUsuario = equipeDAO
                .listarPorUsuario(idUsuario)
                .stream()
                .anyMatch(equipe -> equipe.getIdEquipe() == idEquipe);

        if (!pertenceAoUsuario) {
            throw new IllegalArgumentException(
                    "Equipe não encontrada ou não pertence ao usuário.");
        }
    }
}
