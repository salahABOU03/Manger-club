package com.aipulse.manager.controller;

import com.aipulse.manager.model.Course;
import com.aipulse.manager.model.User;
import com.aipulse.manager.model.Course.Activity;
import com.aipulse.manager.model.Course.Status;
import com.aipulse.manager.service.CourseService;
import com.aipulse.manager.service.UserService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class AffecterMoniteurController {

    @FXML
    private ComboBox<Course> coursCombo;

    @FXML
    private DatePicker datePicker;

    @FXML
    private ComboBox<Activity> activityCombo;

    @FXML
    private ComboBox<User> clientCombo;

    @FXML
    private ComboBox<User> moniteurCombo;

    @FXML
    private ComboBox<Status> statusCombo;

    @FXML
    private Label messageLabel;

    private final CourseService courseService = new CourseService();
    private final UserService userService = new UserService();

    @FXML
    public void initialize() {
        // Charger listes
        coursCombo.getItems().addAll(courseService.getAllCourses());
        moniteurCombo.getItems().addAll(userService.getAllMoniteurs());
        clientCombo.getItems().addAll(userService.getAllClients());

        activityCombo.getItems().addAll(Activity.values());
        statusCombo.getItems().addAll(Status.values());
    }

    @FXML
    public void handleAffecterMoniteur() {
        User selectedMoniteur = moniteurCombo.getValue();

        if (selectedMoniteur == null) {
            messageLabel.setText("Veuillez sélectionner un moniteur.");
            return;
        }

        Course selectedCourse = coursCombo.getValue();

        // Cas 1 : Affecter moniteur à un cours existant
        if (selectedCourse != null) {
            boolean success = courseService.affecterMoniteur(selectedCourse.getId(), selectedMoniteur);
            messageLabel.setText(success ? "Moniteur affecté avec succès !" : "Échec de l'affectation.");
            return;
        }

        // Cas 2 : Créer un nouveau cours avec moniteur
        LocalDate date = datePicker.getValue();
        Activity activity = activityCombo.getValue();
        User client = clientCombo.getValue();
        Status status = statusCombo.getValue();

        if (date == null || activity == null || client == null || status == null) {
            messageLabel.setText("Veuillez remplir tous les champs pour créer un cours.");
            return;
        }

        Course newCourse = new Course();
        newCourse.setDate(date.atStartOfDay());
        newCourse.setActivity(activity);
        newCourse.setClient(client);
        newCourse.setMoniteur(selectedMoniteur);
        newCourse.setStatus(status);

        boolean success = courseService.ajouterCourse(newCourse);
        messageLabel.setText(success ? "Cours ajouté et moniteur assigné !" : "Échec de la création.");
    }

    @FXML
    private void handleRetourDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/dashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) coursCombo.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            messageLabel.setText("Erreur lors du chargement du dashboard");
        }
    }
}
