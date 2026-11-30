
package com.guridex;

import com.guridex.controller.LoginController;
import com.guridex.view.LoginView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        LoginView loginView = new LoginView();

        new LoginController(loginView, stage);

        Scene scene = new Scene(loginView, 500, 450);

        stage.setTitle("Guridex - Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
