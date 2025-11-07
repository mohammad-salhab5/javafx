package org.example3.progfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/org/example3/progfx/login-view.fxml"));

        Parent root = fxmlLoader.load();

        org.example3.progfx.LoginController controller = fxmlLoader.getController();
        controller.setStage(primaryStage);

        primaryStage.setTitle("Library Management System - Login");
        primaryStage.setScene(new Scene(root, 400, 300));
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}