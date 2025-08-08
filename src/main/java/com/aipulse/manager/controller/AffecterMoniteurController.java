package com.aipulse.manager.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.collections.ObservableList;

import com.aipulse.manager.model.Course;
import com.aipulse.manager.model.User;
import com.aipulse.manager.service.CourseService;
import com.aipulse.manager.service.UserService;

import java.util.List;

public class AffecterMoniteurController {

    @FXML
    private ComboBox<Course> coursCombo;

    @FXML
    private ComboBox<User> moniteurCombo;

    @FXML
    private Label messageLabel;

    private final CourseService courseService = new CourseService();
    private final UserService userService = new UserService();

    @FXML
    public void initialize() {
        List<User> moniteurs = userService.getAllMoniteurs();
        List<Course> cours = courseService.getAllCours();

        moniteurCombo.setItems(FXCollections.observableArrayList(moniteurs));
        coursCombo.setItems(FXCollections.observableArrayList(cours));
    }

    @FXML
    public void handleAffecterMoniteur() {
        Course selectedCourse = coursCombo.getValue();
        User selectedMoniteur = moniteurCombo.getValue();

        if (selectedCourse == null || selectedMoniteur == null) {
            messageLabel.setText("Veuillez sélectionner un cours et un moniteur.");
            return;
        }

        boolean success = courseService.affecterMoniteur(selectedCourse.getId(), selectedMoniteur);
        if (success) {
            messageLabel.setText("Moniteur affecté avec succès !");
        } else {
            messageLabel.setText("Échec de l'affectation.");
        }
    }
}
