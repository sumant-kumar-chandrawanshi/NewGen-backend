package com.example.w3schools_backend;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
    @Id
    private String email; // Email ko primary key banayenge
    private String name;
    private String password;
 // User.java model update fields
    private String role; // Stores "USER" or "ADMIN"

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    // Getters and Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}