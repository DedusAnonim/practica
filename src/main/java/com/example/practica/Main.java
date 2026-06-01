package com.example.practica;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.net.URL;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        URL fxmlLocation = getClass().getResource("/com/example/practica/main.fxml");
        if (fxmlLocation == null) {
            System.out.println("Файл main.fxml не найден!");
            System.out.println("Проверьте путь: src/main/resources/com/example/practica/main.fxml");
            return;
        }

        Parent root = FXMLLoader.load(fxmlLocation);
        primaryStage.setTitle("Курсы иностранного языка");
        primaryStage.setScene(new Scene(root, 650, 600));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}