package com.assetmanagement.ui;

public class Session {
    private static Session instance;
    private String username;
    private String email;
    private String role;
    private String securityQuestion;

    // Private constructor to prevent instantiation
    private Session() {}

    // Get the singleton instance of the session
    public static Session getInstance() {
        if (instance == null) {
            instance = new Session();
        }
        return instance;
    }

    // Setters for session data
    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setSecurityQuestion(String securityQuestion) {
        this.securityQuestion = securityQuestion;
    }

    // Getters for session data
    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public String getSecurityQuestion() {
        return securityQuestion;
    }
}
