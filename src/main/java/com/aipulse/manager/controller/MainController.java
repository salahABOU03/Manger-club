package com.aipulse.manager.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

public class MainController {

    @FXML
    private StackPane contentArea;

    @FXML
    public void initialize() {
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
