/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aipulse.manager.model;

/**
 *
 * @author Dark
 */
public class User {
    private Long id;
    private String username;
    private String password;
    private Role role;

    public enum Role {
        ADMIN, MONITEUR, CLIENT
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    @Override
    
   public String toString() {
    return  this.getUsername(); // adapte selon ton modèle
   }

}