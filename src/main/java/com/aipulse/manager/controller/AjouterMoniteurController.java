package com.aipulse.manager.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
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
}