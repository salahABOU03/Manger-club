package com.aipulse.manager.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import com.aipulse.manager.model.User;
import com.aipulse.manager.model.User.Role;
import com.aipulse.manager.service.UserService;

public class AjouterMoniteurController {

    @FXML
    private TextField usernameField;

    @FXML
    private TextField passwordField;

    @FXML
    private Label messageLabel;

    private final UserService userService = new UserService();

    @FXML
    private void handleAjouterMoniteur() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Champs requis !");
            return;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(Role.MONITEUR);

        boolean success = userService.ajouterMoniteur(user);
        messageLabel.setText(success ? "Ajouté avec succès" : "Erreur");
    }

    @FXML
private void handleRetourDashboard() {
    try {
        // Charger le fichier FXML du dashboard
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/dashboard.fxml"));
        Parent root = loader.load();

        // Récupérer la fenêtre actuelle (Stage)
        Stage stage = (Stage) usernameField.getScene().getWindow();

        // Créer une nouvelle scène avec le contenu du dashboard
        Scene scene = new Scene(root);

        // Optionnel : appliquer un CSS commun si tu en as
        // scene.getStylesheets().add(getClass().getResource("/styles/app.css").toExternalForm());

        // Définir la nouvelle scène dans la fenêtre
        stage.setScene(scene);

        // Afficher la scène (en général déjà affiché, mais ça ne fait pas de mal)
        stage.show();

    } catch (IOException e) {
        e.printStackTrace();
        messageLabel.setText("Erreur lors du chargement du dashboard");
    }
}

}
