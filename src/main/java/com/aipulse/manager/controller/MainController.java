package com.aipulse.manager.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

public class MainController {

    @FXML
    private StackPane contentArea;

    @FXML
    private ImageView logoImage;

    @FXML
    public void initialize() {
        // Charger le logo correctement
        logoImage.setImage(new Image(getClass().getResource("/images/logo.png").toExternalForm()));

        // Charger le Dashboard par défaut
        loadPage("/fxml/dashboard.fxml");
    }

    private void loadPage(String fxmlPath) {
        try {
            Pane view = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void showDashboard() {
        loadPage("/fxml/dashboard.fxml");
    }

    @FXML
    private void showAjouterMoniteur() {
        loadPage("/fxml/ajouterMoniteur.fxml");
    }

    @FXML
    private void showAffecterMoniteur() {
        loadPage("/fxml/affecterMoniteur.fxml");
    }
}
