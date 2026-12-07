package com.yassine.yassinebahadiexamendesignpatternsenset.javafx;
import javafx.application.Application;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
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

    private final TableView<ExpeditionRow> table = new TableView<>();

    private final Label totalExpeditions = new Label("0");
    private final Label totalPreparation = new Label("0");
    private final Label totalCost = new Label("0.00 DH");

    private final Label message = new Label();

    private final String primary = "#2563EB";
    private final String dark = "#172554";
    private final String background = "#F4F7FB";

    @Override
    public void start(Stage stage) {

        // ================= SIDEBAR =================

        Label logo = new Label("ENSET");
        logo.setFont(Font.font("Arial", 25));
        logo.setTextFill(Color.WHITE);
        logo.setStyle("-fx-font-weight: bold;");

        Label logoSubtitle = new Label("LOGISTICS MANAGEMENT");
        logoSubtitle.setStyle(
                "-fx-text-fill: #94A3B8;" +
                        "-fx-font-size: 9px;" +
                        "-fx-font-weight: bold;"
        );

        VBox brand = new VBox(5, logo, logoSubtitle);
        brand.setPadding(new Insets(28, 20, 35, 20));

        Label menuTitle = new Label("MENU PRINCIPAL");
        menuTitle.setStyle(
                "-fx-text-fill: #94A3B8;" +
                        "-fx-font-size: 10px;" +
                        "-fx-font-weight: bold;"
        );

        Button dashboardButton = sidebarButton("▦   Tableau de bord", true);
        Button expeditionButton = sidebarButton("□   Expéditions", false);
        Button trackingButton = sidebarButton("◎   Suivi des colis", false);

        VBox menu = new VBox(
                10,
                menuTitle,
                dashboardButton,
                expeditionButton,
                trackingButton
        );
        menu.setPadding(new Insets(0, 14, 0, 14));

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        Label footer = new Label("Projet académique\nDesign Patterns & AOP");
        footer.setStyle(
                "-fx-text-fill: #94A3B8;" +
                        "-fx-font-size: 11px;"
        );
        footer.setPadding(new Insets(20));

        VBox sidebar = new VBox(
                brand,
                menu,
                sidebarSpacer,
                footer
        );

        sidebar.setPrefWidth(225);
        sidebar.setMinWidth(225);
        sidebar.setStyle("-fx-background-color: " + dark + ";");

        // ================= HEADER =================

        Label pageTitle = new Label("Tableau de bord");
        pageTitle.setFont(Font.font("Arial", 25));
        pageTitle.setStyle(
                "-fx-font-weight: bold;" +
                        "-fx-text-fill: #0F172A;"
        );

        Label pageSubtitle = new Label(
                "Gérez et suivez vos expéditions en temps réel."
        );
        pageSubtitle.setStyle("-fx-text-fill: #64748B;");

        VBox heading = new VBox(6, pageTitle, pageSubtitle);

        Label userName = new Label("Administrateur");
        userName.setStyle(
                "-fx-text-fill: #334155;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-color: white;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 10 16 10 16;"
        );

        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        HBox header = new HBox(heading, headerSpacer, userName);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(25, 30, 20, 30));

        // ================= STATISTICS =================

        VBox card1 = createStatCard(
                "TOTAL EXPÉDITIONS",
                totalExpeditions,
                "Nombre de colis enregistrés",
                "#DBEAFE"
        );

        VBox card2 = createStatCard(
                "EN PRÉPARATION",
                totalPreparation,
                "Expéditions à traiter",
                "#FEF3C7"
        );

        VBox card3 = createStatCard(
                "COÛT TOTAL",
                totalCost,
                "Somme des tarifs calculés",
                "#DCFCE7"
        );

        HBox statistics = new HBox(18, card1, card2, card3);
        HBox.setHgrow(card1, Priority.ALWAYS);
        HBox.setHgrow(card2, Priority.ALWAYS);
        HBox.setHgrow(card3, Priority.ALWAYS);

        // ================= FORMULAIRE =================

        Label formTitle = new Label("Nouvelle expédition");
        formTitle.setFont(Font.font("Arial", 18));
        formTitle.setStyle("-fx-font-weight: bold; -fx-text-fill: #0F172A;");

        Label formDescription = new Label(
                "Renseignez les informations du colis."
        );
        formDescription.setStyle("-fx-text-fill: #64748B;");

        TextField reference = new TextField();
        reference.setPromptText("Ex : COL001");
        styleInput(reference);

        TextField poids = new TextField();
        poids.setPromptText("Ex : 2");
        styleInput(poids);

        TextField distance = new TextField();
        distance.setPromptText("Ex : 90");
        styleInput(distance);

        ComboBox<String> tarif = new ComboBox<>();
        tarif.getItems().addAll("Standard", "Express");
        tarif.setValue("Standard");
        tarif.setMaxWidth(Double.MAX_VALUE);
        tarif.setStyle(
                "-fx-background-color: #F8FAFC;" +
                        "-fx-background-radius: 8;"
        );

        Button ajouter = new Button("＋  Ajouter l'expédition");
        ajouter.setMaxWidth(Double.MAX_VALUE);
        ajouter.setStyle(
                "-fx-background-color: " + primary + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 12;" +
                        "-fx-cursor: hand;"
        );

        Button reset = new Button("Réinitialiser");
        reset.setMaxWidth(Double.MAX_VALUE);
        reset.setStyle(
                "-fx-background-color: #F1F5F9;" +
                        "-fx-text-fill: #334155;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 11;" +
                        "-fx-cursor: hand;"
        );

        message.setWrapText(true);
        message.setStyle("-fx-font-size: 12px;");

        VBox form = new VBox(
                12,
                formTitle,
                formDescription,
                new Label("Référence du colis"),
                reference,
                new Label("Poids (kg)"),
                poids,
                new Label("Distance totale (km)"),
                distance,
                new Label("Type de tarification"),
                tarif,
                ajouter,
                reset,
                message
        );

        form.setPadding(new Insets(22));
        form.setPrefWidth(310);
        form.setMinWidth(270);
        form.setMaxWidth(330);
        form.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 14;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 14;"
        );

        // ================= TABLEAU =================

        Label tableTitle = new Label("Liste des expéditions");
        tableTitle.setFont(Font.font("Arial", 18));
        tableTitle.setStyle("-fx-font-weight: bold; -fx-text-fill: #0F172A;");

        Label tableSubtitle = new Label(
                "Consultez les colis enregistrés."
        );
        tableSubtitle.setStyle("-fx-text-fill: #64748B;");

        configureTable();

        VBox tablePanel = new VBox(
                12,
                tableTitle,
                tableSubtitle,
                table
        );

        tablePanel.setPadding(new Insets(22));
        tablePanel.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 14;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 14;"
        );

        VBox.setVgrow(table, Priority.ALWAYS);
        HBox.setHgrow(tablePanel, Priority.ALWAYS);

        // ================= ACTIONS =================

        ajouter.setOnAction(event -> {

            String ref = reference.getText().trim();

            if (ref.isEmpty()
                    || poids.getText().isBlank()
                    || distance.getText().isBlank()) {

                showMessage("Veuillez remplir tous les champs.", false);
                return;
            }

            // Éviter les références en double
            boolean exists = table.getItems().stream()
                    .anyMatch(row -> row.reference().equalsIgnoreCase(ref));

            if (exists) {
                showMessage("Cette référence existe déjà.", false);
                return;
            }

            try {

                double p = Double.parseDouble(
                        poids.getText().trim().replace(",", ".")
                );

                double d = Double.parseDouble(
                        distance.getText().trim().replace(",", ".")
                );

                if (!Double.isFinite(p) || !Double.isFinite(d)
                        || p <= 0 || d <= 0) {
                    showMessage(
                            "Le poids et la distance doivent être positifs.",
                            false
                    );
                    return;
                }

                double cout;

                if ("Standard".equals(tarif.getValue())) {
                    cout = 5 + (0.08 * d) + (1.50 * p);
                } else {
                    cout = 10 + (0.12 * d) + (2 * p);
                }

                table.getItems().add(new ExpeditionRow(
                        ref,
                        String.format(Locale.FRANCE, "%.2f kg", p),
                        String.format(Locale.FRANCE, "%.2f km", d),
                        tarif.getValue(),
                        String.format(Locale.FRANCE, "%.2f DH", cout),
                        "Préparation"
                ));

                showMessage("Expédition ajoutée avec succès.", true);

                reference.clear();
                poids.clear();
                distance.clear();
                tarif.setValue("Standard");

                updateStatistics();

            } catch (NumberFormatException e) {
                showMessage(
                        "Veuillez saisir des valeurs numériques valides.",
                        false
                );
            }
        });

        reset.setOnAction(event -> {
            reference.clear();
            poids.clear();
            distance.clear();
            tarif.setValue("Standard");
            showMessage("Formulaire réinitialisé.", true);
        });

        // ================= LAYOUT FINAL =================

        VBox mainContent = new VBox(
                22,
                header,
                statistics,
                new HBox(18, form, tablePanel)
        );

        mainContent.setPadding(new Insets(0, 30, 30, 30));
        VBox.setVgrow(mainContent.getChildren().get(2), Priority.ALWAYS);

        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(mainContent);
        root.setStyle("-fx-background-color: " + background + ";");

        Scene scene = new Scene(root, 1250, 780);

        stage.setTitle("ENSET | Gestion des expéditions");
        stage.setScene(scene);
        stage.setMinWidth(1050);
        stage.setMinHeight(680);
        stage.show();
    }

    // ================= MÉTHODES UTILITAIRES =================

    private Button sidebarButton(String text, boolean selected) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setStyle(
                "-fx-background-color: "
                        + (selected ? "#2563EB" : "transparent") + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 12px;" +
                        "-fx-padding: 13;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );
        return button;
    }

    private VBox createStatCard(
            String title,
            Label value,
            String description,
            String accent
    ) {
        Label heading = new Label(title);
        heading.setStyle(
                "-fx-text-fill: #64748B;" +
                        "-fx-font-size: 10px;" +
                        "-fx-font-weight: bold;"
        );

        value.setFont(Font.font("Arial", 25));
        value.setStyle(
                "-fx-text-fill: #0F172A;" +
                        "-fx-font-weight: bold;"
        );

        Label detail = new Label(description);
        detail.setStyle("-fx-text-fill: #94A3B8; -fx-font-size: 11px;");

        VBox card = new VBox(10, heading, value, detail);
        card.setPadding(new Insets(20));
        card.setMinWidth(150);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 14;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 14;" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.04), 10, 0, 0, 3);"
        );

        return card;
    }

    private void styleInput(TextField field) {
        field.setMaxWidth(Double.MAX_VALUE);
        field.setStyle(
                "-fx-background-color: #F8FAFC;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 11;"
        );
    }

    private void configureTable() {

        TableColumn<ExpeditionRow, String> referenceColumn =
                new TableColumn<>("Référence");

        referenceColumn.setCellValueFactory(data ->
                data.getValue().referenceProperty()
        );

        TableColumn<ExpeditionRow, String> poidsColumn =
                new TableColumn<>("Poids");

        poidsColumn.setCellValueFactory(data ->
                data.getValue().poidsProperty()
        );

        TableColumn<ExpeditionRow, String> distanceColumn =
                new TableColumn<>("Distance");

        distanceColumn.setCellValueFactory(data ->
                data.getValue().distanceProperty()
        );

        TableColumn<ExpeditionRow, String> tarifColumn =
                new TableColumn<>("Tarif");

        tarifColumn.setCellValueFactory(data ->
                data.getValue().tarifProperty()
        );

        TableColumn<ExpeditionRow, String> coutColumn =
                new TableColumn<>("Coût");

        coutColumn.setCellValueFactory(data ->
                data.getValue().coutProperty()
        );

        TableColumn<ExpeditionRow, String> etatColumn =
                new TableColumn<>("État");

        etatColumn.setCellValueFactory(data ->
                data.getValue().etatProperty()
        );

        table.getColumns().addAll(
                referenceColumn,
                poidsColumn,
                distanceColumn,
                tarifColumn,
                coutColumn,
                etatColumn
        );

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        table.setPlaceholder(
                new Label("Aucune expédition enregistrée")
        );

        table.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: transparent;"
        );
    }

    private void showMessage(String text, boolean success) {
        message.setText(text);
        message.setTextFill(
                success ? Color.web("#16A34A") : Color.web("#DC2626")
        );
    }

    private void updateStatistics() {

        int total = table.getItems().size();

        long preparation = table.getItems().stream()
                .filter(row -> row.etat().equals("Préparation"))
                .count();

        double cout = table.getItems().stream()
                .mapToDouble(row ->
                        Double.parseDouble(
                                row.cout().replace(" DH", "")
                                        .replace(",", ".")
                        )
                )
                .sum();

        totalExpeditions.setText(String.valueOf(total));
        totalPreparation.setText(String.valueOf(preparation));
        totalCost.setText(
                String.format(Locale.FRANCE, "%.2f DH", cout)
        );
    }

    // ================= MODÈLE DU TABLEAU =================

    private static class ExpeditionRow {

        private final SimpleStringProperty reference;
        private final SimpleStringProperty poids;
        private final SimpleStringProperty distance;
        private final SimpleStringProperty tarif;
        private final SimpleStringProperty cout;
        private final SimpleStringProperty etat;

        public ExpeditionRow(
                String reference,
                String poids,
                String distance,
                String tarif,
                String cout,
                String etat
        ) {
            this.reference = new SimpleStringProperty(reference);
            this.poids = new SimpleStringProperty(poids);
            this.distance = new SimpleStringProperty(distance);
            this.tarif = new SimpleStringProperty(tarif);
            this.cout = new SimpleStringProperty(cout);
            this.etat = new SimpleStringProperty(etat);
        }

        public String reference() {
            return reference.get();
        }

        public String cout() {
            return cout.get();
        }

        public String etat() {
            return etat.get();
        }

        public SimpleStringProperty referenceProperty() {
            return reference;
        }

        public SimpleStringProperty poidsProperty() {
            return poids;
        }

        public SimpleStringProperty distanceProperty() {
            return distance;
        }

        public SimpleStringProperty tarifProperty() {
            return tarif;
        }

        public SimpleStringProperty coutProperty() {
            return cout;
        }

        public SimpleStringProperty etatProperty() {
            return etat;
        }
    }
}