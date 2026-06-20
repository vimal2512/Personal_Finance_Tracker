package com.persoanal_finance.dto;

public class LoginRequest {
    private String email;
    private String password;

    // No-arg constructor (required by Spring)
    public LoginRequest() {}

    // Getters
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    // Setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
