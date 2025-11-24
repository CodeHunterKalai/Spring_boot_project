package com.backend_project.backend_project.dto;

public class LoginResponse {
    public String message;
    public String token;

    public LoginResponse(String message, String token) {
        this.message = message;
        this.token = token;
    }
}
