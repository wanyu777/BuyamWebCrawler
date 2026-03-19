package com.example.webcrawler.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class SignupRequest {

    @NotBlank(message = "Name must not be empty")
    @Pattern(
            regexp = "^[a-zA-Z].*[a-zA-Z].*$",
            message = "Name must have at least two letters"
    )
    private String name;

    @NotBlank(message = "Email is required!")
    @Email(message = "Invalid email!")
    private String email;

    @NotBlank(message = "Password required")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{8,}$",
            message = "Password must be at least 8 characters, include uppercase, lowercase and special character"
    )
    private String password;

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
}
