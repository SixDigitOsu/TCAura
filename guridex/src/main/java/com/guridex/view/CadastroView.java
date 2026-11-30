
package com.guridex.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CadastroView extends VBox {

    private final TextField campoNome = new TextField();
    private final TextField campoEmail = new TextField();
    private final PasswordField campoSenha = new PasswordField();

    private final Button btnCadastrar = new Button("Cadastrar");
    private final Button btnVoltar = new Button("Voltar");

    private final Label mensagem = new Label();

    public CadastroView() {

        Label titulo = new Label("Criar conta");
        titulo.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        campoNome.setPromptText("Nome");
        campoEmail.setPromptText("E-mail");
        campoSenha.setPromptText("Senha");

        campoNome.setMaxWidth(250);
        campoEmail.setMaxWidth(250);
        campoSenha.setMaxWidth(250);

        btnCadastrar.setMaxWidth(250);
        btnVoltar.setMaxWidth(250);

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(30));

        getChildren().addAll(
                titulo,
                campoNome,
                campoEmail,
                campoSenha,
                btnCadastrar,
                btnVoltar,
                mensagem
        );
    }

    public TextField getCampoNome() {
        return campoNome;
    }

    public TextField getCampoEmail() {
        return campoEmail;
    }

    public PasswordField getCampoSenha() {
        return campoSenha;
    }

    public Button getBtnCadastrar() {
        return btnCadastrar;
    }

    public Button getBtnVoltar() {
        return btnVoltar;
    }

    public void mostrarMensagem(String texto) {
        mensagem.setText(texto);
    }
}
