package com.aipulse.manager.controller;


import javafx.scene.web.WebView;
import javafx.scene.web.WebEngine;

import com.aipulse.manager.model.Course;
import com.aipulse.manager.model.User;
import com.aipulse.manager.service.CourseService;
import com.aipulse.manager.service.UserService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.beans.property.SimpleStringProperty;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class DashboardController {

    
    @FXML
private WebView weatherWebView;

    @FXML private TableView<Course> courseTable;
    @FXML private TableColumn<Course, String> colCourseDate;
    @FXML private TableColumn<Course, String> colCourseActivity;
    @FXML private TableColumn<Course, String> colCourseStatus;
    @FXML private TableColumn<Course, String> colCourseMoniteur;

    @FXML private TableView<User> moniteurTable;
    @FXML private TableColumn<User, String> colMoniteurId;
    @FXML private TableColumn<User, String> colMoniteurName;

    private final CourseService courseService = new CourseService();
    private final UserService userService = new UserService();

    @FXML
    public void initialize() {
        setupCourseTable();
        setupMoniteurTable();

        loadCourses();
        loadMoniteurs();

// Charger le widget Windguru sans utiliser de Text Blocks
String windguruHtml =
    "<html>" +
    "<body style='margin:0;padding:0;'>" +
    "<iframe src='https://www.windguru.cz/26' " +  // Remplace 123456 par l'ID de ton spot
    "width='400' height='300' frameborder='0'></iframe>" +
    "</body>" +
    "</html>";

weatherWebView.getEngine().loadContent(windguruHtml, "text/html");

        
    }

    private void setupCourseTable() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        colCourseDate.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getDate() != null ?
                        data.getValue().getDate().format(formatter) : "")
        );

        colCourseActivity.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getActivity() != null ?
                        data.getValue().getActivity().name() : "")
        );

        colCourseStatus.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getStatus() != null ?
                        data.getValue().getStatus().name() : "")
        );

        colCourseMoniteur.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getMoniteur() != null ?
                        data.getValue().getMoniteur().getUsername() : "")
        );
    }

    private void setupMoniteurTable() {
        colMoniteurId.setCellValueFactory(data ->
                new SimpleStringProperty(String.valueOf(data.getValue().getId()))
        );

        colMoniteurName.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getUsername())
        );
    }

    private void loadCourses() {
        ObservableList<Course> courses = FXCollections.observableArrayList(courseService.getAllCourses());
        courseTable.setItems(courses);
    }

    private void loadMoniteurs() {
        ObservableList<User> moniteurs = FXCollections.observableArrayList(userService.getAllMoniteurs());
        moniteurTable.setItems(moniteurs);
    }

    public void goToAjouterMoniteur(ActionEvent event) {
        switchScene(event, "/fxml/AjouterMoniteur.fxml");
    }

    public void goToAffecterMoniteur(ActionEvent event) {
        switchScene(event, "/fxml/AffecterMoniteur.fxml");
    }

    private void switchScene(ActionEvent event, String fxml) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxml));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
