
package com.guridex.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;

public class AnaliseEquipeView extends VBox {

    private final Label titulo = new Label("Análise da equipe");
    private final TextArea areaRelatorio = new TextArea();
    private final Button btnVoltar = new Button("Voltar");

    public AnaliseEquipeView() {

        titulo.setStyle(
            "-fx-font-size: 24px; -fx-font-weight: bold;"
        );

        areaRelatorio.setEditable(false);
        areaRelatorio.setWrapText(true);
        areaRelatorio.setPrefSize(550, 400);

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(25));

        getChildren().addAll(
            titulo,
            areaRelatorio,
            btnVoltar
        );
    }

    public TextArea getAreaRelatorio() {
        return areaRelatorio;
    }

    public Button getBtnVoltar() {
        return btnVoltar;
    }

    public void mostrarRelatorio(String texto) {
        areaRelatorio.setText(texto);
    }
}
