package com.yassine.yassinebahadiexamendesignpatternsenset.javafx;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;


import java.util.Locale;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        // ================= HEADER =================

        Label title = new Label("Gestion des expéditions");
        title.setFont(Font.font("Arial", 26));
        title.setTextFill(Color.WHITE);

        Label subtitle = new Label("Suivi et gestion des colis");
        subtitle.setTextFill(Color.LIGHTGRAY);

        VBox header = new VBox(8, title, subtitle);
        header.setPadding(new Insets(25));
        header.setStyle("-fx-background-color: #172554;");

        // ================= FORMULAIRE =================

        Label formTitle = new Label("Nouvelle expédition");
        formTitle.setFont(Font.font("Arial", 18));

        TextField reference = new TextField();
        reference.setPromptText("Référence du colis");

        TextField poids = new TextField();
        poids.setPromptText("Poids (kg)");

        TextField distance = new TextField();
        distance.setPromptText("Distance (km)");

        ComboBox<String> tarif = new ComboBox<>();
        tarif.getItems().addAll("Standard", "Express");
        tarif.setValue("Standard");
        tarif.setMaxWidth(Double.MAX_VALUE);

        Button ajouter = new Button("Ajouter l'expédition");

        ajouter.setMaxWidth(Double.MAX_VALUE);
        ajouter.setStyle(
                "-fx-background-color: #2563eb;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 10;"
        );

        Label resultat = new Label();
        resultat.setWrapText(true);

        VBox form = new VBox(
                12,
                formTitle,
                new Label("Référence"), reference,
                new Label("Poids (kg)"), poids,
                new Label("Distance (km)"), distance,
                new Label("Tarification"), tarif,
                ajouter,
                resultat
        );

        form.setPadding(new Insets(20));
        form.setMaxWidth(350);
        form.setPrefWidth(320);
        form.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;"
        );

        // ================= TABLEAU =================

        Label tableTitle = new Label("Tableau de suivi");
        tableTitle.setFont(Font.font("Arial", 18));

        TableView<String> table = new TableView<>();

        TableColumn<String, String> column =
                new TableColumn<>("Expéditions");

        column.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue()
                )
        );

        column.setPrefWidth(500);
        column.setMaxWidth(1000);

        table.getColumns().add(column);
        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );
        table.setPlaceholder(
                new Label("Aucune expédition enregistrée")
        );

        // ================= ACTION AJOUTER =================

        ajouter.setOnAction(event -> {

            String ref = reference.getText().trim();

            if (ref.isEmpty()
                    || poids.getText().isBlank()
                    || distance.getText().isBlank()) {

                resultat.setText("Veuillez remplir tous les champs.");
                resultat.setTextFill(Color.RED);
                return;
            }

            try {

                double p = Double.parseDouble(
                        poids.getText().trim().replace(",", ".")
                );

                double d = Double.parseDouble(
                        distance.getText().trim().replace(",", ".")
                );

                if (p <= 0 || d <= 0) {
                    resultat.setText(
                            "Le poids et la distance doivent être positifs."
                    );
                    resultat.setTextFill(Color.RED);
                    return;
                }

                // Calcul du coût selon la stratégie choisie
                double cout;

                if ("Standard".equals(tarif.getValue())) {
                    cout = 5 + (0.08 * d) + (1.50 * p);
                } else {
                    cout = 10 + (0.12 * d) + (2 * p);
                }

                // Ajout dans le tableau
                table.getItems().add(
                        ref + " | "
                                + p + " kg | "
                                + d + " km | "
                                + tarif.getValue() + " | "
                                + String.format(Locale.FRANCE, "%.2f DH", cout)
                                + " | Préparation"
                );

                resultat.setText("Expédition ajoutée avec succès !");
                resultat.setTextFill(Color.GREEN);

                reference.clear();
                poids.clear();
                distance.clear();

                tarif.setValue("Standard");

            } catch (NumberFormatException e) {

                resultat.setText(
                        "Veuillez saisir des valeurs numériques valides."
                );
                resultat.setTextFill(Color.RED);
            }
        });

        // ================= CONTENU PRINCIPAL =================

        VBox right = new VBox(15, tableTitle, table);
        right.setPadding(new Insets(20));

        VBox.setVgrow(table, Priority.ALWAYS);

        HBox content = new HBox(20, form, right);
        content.setPadding(new Insets(25));
        content.setAlignment(Pos.TOP_CENTER);

        HBox.setHgrow(right, Priority.ALWAYS);

        // ================= FENÊTRE =================

        BorderPane root = new BorderPane();

        root.setTop(header);
        root.setCenter(content);

        root.setStyle("-fx-background-color: #f1f5f9;");

        Scene scene = new Scene(root, 1100, 650);

        stage.setTitle("ENSET - Gestion des expéditions");
        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(550);
        stage.show();
    }
}