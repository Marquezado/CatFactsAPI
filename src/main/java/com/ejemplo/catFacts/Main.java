package com.ejemplo.catFacts;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.control.Label;

public class Main extends Application {

    private Label factLabel;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        factLabel = new Label("Presiona el boton para obtener un dato curioso");
        factLabel.setWrapText(true);
        factLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #333;");

        Button fetchButton = new Button("Obtener dato");
        fetchButton.setOnAction( e -> {
            try {
                CatFact fact = ApiService.fetchCatFact();
                factLabel.setText(fact.fact);

            } catch (Exception ex){
                factLabel.setText("error: " + ex.getMessage());
            }
        });

        VBox root = new VBox(15, factLabel, fetchButton);
        root.setStyle("-fx-padding: 20; -fx-aligment: center");
        Scene scene = new Scene(root, 400, 200);

        stage.setScene(scene);
        stage.setTitle("Cat Facts API");
        stage.show();
    }
}