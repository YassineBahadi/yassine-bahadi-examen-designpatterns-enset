package com.yassine.yassinebahadiexamendesignpatternsenset.javafx;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.stage.Stage;

/**
 * @author pc
 **/
public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        Label titre = new Label("Gestion des expéditions");

        TextField reference = new TextField();
        reference.setPromptText("Référence du colis");

        TextField poids = new TextField();
        poids.setPromptText("Poids (kg)");

        Button creer = new Button("Créer expédition");
        Button estimer = new Button("Estimer le coût");
        Button expedier = new Button("Expédier");
        Button livrer = new Button("Confirmer livraison");

        Label resultat = new Label("État : Préparation");

        creer.setOnAction(e ->
                resultat.setText("Expédition créée : "
                        + reference.getText()));

        estimer.setOnAction(e ->
                resultat.setText("Estimation disponible"));

        expedier.setOnAction(e ->
                resultat.setText("État : En transit"));

        livrer.setOnAction(e ->
                resultat.setText("État : Livrée"));

        VBox root = new VBox(15,
                titre,
                reference,
                poids,
                creer,
                estimer,
                expedier,
                livrer,
                resultat
        );

        root.setStyle("-fx-padding: 25;");

        stage.setScene(new Scene(root, 450, 500));
        stage.setTitle("Logistique - Gestion des expéditions");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}