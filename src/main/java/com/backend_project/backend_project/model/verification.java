package com.backend_project.backend_project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "verifications")
public class verification {

    @Id
    private String id;

    private String name;
    private String email;
    private String password; // hashed
    private String otp;
    private long expiresAt;

    public verification() {}

    // getters & setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getOtp() { return otp; }
    public long getExpiresAt() { return expiresAt; }

    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setOtp(String otp) { this.otp = otp; }
    public void setExpiresAt(long expiresAt) { this.expiresAt = expiresAt; }
}
