package com.guridex.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class LoginView extends VBox {

    private final TextField campoEmail = new TextField();
    private final PasswordField campoSenha = new PasswordField();

    private final Button btnEntrar = new Button("Entrar");
    private final Button btnCadastrar = new Button("Criar conta");

    private final Label mensagem = new Label();

    public LoginView() {

        Label titulo = new Label("Guridex");
        titulo.setStyle("-fx-font-size: 30px; -fx-font-weight: bold;");

        Label subtitulo = new Label("Entre na sua conta");

        campoEmail.setPromptText("E-mail");
        campoSenha.setPromptText("Senha");

        campoEmail.setMaxWidth(250);
        campoSenha.setMaxWidth(250);

        btnEntrar.setMaxWidth(250);
        btnCadastrar.setMaxWidth(250);

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(30));

        getChildren().addAll(
                titulo,
                subtitulo,
                campoEmail,
                campoSenha,
                btnEntrar,
                btnCadastrar,
                mensagem
        );
    }

    public TextField getCampoEmail() {
        return campoEmail;
    }

    public PasswordField getCampoSenha() {
        return campoSenha;
    }

    public Button getBtnEntrar() {
        return btnEntrar;
    }

    public Button getBtnCadastrar() {
        return btnCadastrar;
    }

    public void mostrarMensagem(String texto) {
        mensagem.setText(texto);
    }
}