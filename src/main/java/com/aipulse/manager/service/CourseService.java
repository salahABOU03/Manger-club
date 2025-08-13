    package com.aipulse.manager.service;

    import com.aipulse.manager.model.Course;
    import com.aipulse.manager.model.User;
    import com.fasterxml.jackson.databind.ObjectMapper;
    import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

    import java.util.*;
    import java.net.URI;
    import java.net.http.HttpClient;
    import java.net.http.HttpRequest;
    import java.net.http.HttpResponse;

    public class CourseService {
        private static final String BASE_URL = "http://localhost:8080/api/courses";
        private final HttpClient client = HttpClient.newHttpClient();
        private final ObjectMapper mapper;

        public CourseService() {
            this.mapper = new ObjectMapper();
            this.mapper.registerModule(new JavaTimeModule()); // Gestion des LocalDateTime
        }

        // Ancienne méthode renommée pour correspondre à l'appel du contrôleur
        public List<Course> getAllCourses() {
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

        // Compatibilité avec ton ancien nom
        public List<Course> getAllCours() {
            return getAllCourses();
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

        // Nouvelle méthode pour ajouter un cours
        public boolean ajouterCourse(Course course) {
            try {
                String json = mapper.writeValueAsString(course);
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(BASE_URL))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(json))
                        .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                return response.statusCode() == 200 || response.statusCode() == 201;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }
