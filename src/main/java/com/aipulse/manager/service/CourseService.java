/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aipulse.manager.service;

import com.aipulse.manager.model.Course;
import com.aipulse.manager.model.User;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CourseService {
    private static final String BASE_URL = "http://localhost:8080/api/courses";
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Course> getAllCours() {
    try {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() == 200) {
            return Arrays.asList(mapper.readValue(response.body(), Course[].class));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return Collections.emptyList();
}

    public boolean affecterMoniteur(Long courseId, User moniteur) {
        try {
            String json = mapper.writeValueAsString(moniteur);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/" + courseId + "/moniteur"))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
