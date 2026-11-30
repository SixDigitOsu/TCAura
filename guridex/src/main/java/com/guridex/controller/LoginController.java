
package com.guridex.controller;

import com.guridex.model.Usuario;
import com.guridex.service.UsuarioService;
import com.guridex.view.LoginView;
import com.guridex.view.PokemonSearchView;
import com.guridex.view.CadastroView;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class LoginController {

    private final LoginView view;
    private final UsuarioService usuarioService;
    private final Stage stage;

    public LoginController(LoginView view, Stage stage) {
        this.view = view;
        this.stage = stage;
        this.usuarioService = new UsuarioService();

        configurarEventos();
    }

    private void configurarEventos() {
        view.getBtnCadastrar().setOnAction(event -> abrirCadastro());
        view.getBtnEntrar().setOnAction(event -> entrar());
    }

    private void entrar() {
        String email = view.getCampoEmail().getText();
        String senha = view.getCampoSenha().getText();

        try {
            Usuario usuario = usuarioService.login(email, senha);

            if (usuario == null) {
                view.mostrarMensagem("E-mail ou senha incorretos.");
                return;
            }

            abrirPesquisa(usuario);

        } catch (Exception e) {
            view.mostrarMensagem(e.getMessage());
        }
    }

    private void abrirCadastro() {
        CadastroView cadastroView = new CadastroView();
        new CadastroController(cadastroView, stage);

        stage.setScene(new Scene(cadastroView, 500, 450));
        stage.setTitle("Guridex - Cadastro");
    }

    private void abrirPesquisa(Usuario usuario) {
        PokemonSearchView pesquisaView = new PokemonSearchView();

        new PokemonSearchController(pesquisaView, usuario, stage);

        Scene scene = new Scene(pesquisaView, 600, 500);

        stage.setScene(scene);
        stage.setTitle("Guridex - Pesquisa de Pokémon");
    }
}
