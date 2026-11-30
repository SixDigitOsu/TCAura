
package com.guridex.controller;

import com.guridex.model.Usuario;
import com.guridex.service.UsuarioService;
import com.guridex.view.CadastroView;
import com.guridex.view.LoginView;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class CadastroController {

    private final CadastroView view;
    private final Stage stage;
    private final UsuarioService usuarioService;

    public CadastroController(CadastroView view, Stage stage) {

        this.view = view;
        this.stage = stage;
        this.usuarioService = new UsuarioService();

        configurarEventos();
    }

    private void configurarEventos() {

        view.getBtnCadastrar().setOnAction(event -> cadastrar());
        view.getBtnVoltar().setOnAction(event -> voltar());
    }

    private void cadastrar() {

        Usuario usuario = new Usuario();

        usuario.setNome(view.getCampoNome().getText());
        usuario.setEmail(view.getCampoEmail().getText());
        usuario.setSenha(view.getCampoSenha().getText());

        try {

            usuarioService.cadastrar(usuario);

            view.mostrarMensagem("Cadastro realizado com sucesso!");

            voltar();

        } catch (Exception e) {

            view.mostrarMensagem(e.getMessage());
        }
    }

    private void voltar() {

        LoginView loginView = new LoginView();

        new LoginController(loginView, stage);

        stage.setScene(new Scene(loginView, 500, 450));
        stage.setTitle("Guridex - Login");
    }
}
