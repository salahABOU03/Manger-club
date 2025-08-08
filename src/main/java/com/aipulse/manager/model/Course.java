/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aipulse.manager.model;


import java.time.LocalDateTime;

public class Course {
    private Long id;
    private LocalDateTime date;
    private User moniteur;
    private User client;
    private Status status;
    private Activity activity;

    public enum Status { EN_ATTENTE, CONFIRME, ANNULE }
    public enum Activity { SURF, WINDSURF, KITESURF, WINGFOIL }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public User getMoniteur() { return moniteur; }
    public void setMoniteur(User moniteur) { this.moniteur = moniteur; }

    public User getClient() { return client; }
    public void setClient(User client) { this.client = client; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public Activity getActivity() { return activity; }
    public void setActivity(Activity activity) { this.activity = activity; }
}