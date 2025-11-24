package com.backend_project.backend_project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "userData")
public class User {

    @Id
    private String id;

    private String name;
    private String email;
    private String password;
    private boolean verified;

    public User() {}

    // Constructor your controller EXPECTS (3 params)
    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.verified = false;
    }

    // Full constructor (optional)
    public User(String name, String email, String password, boolean verified) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.verified = verified;
    }

    // Getters & Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }
}
