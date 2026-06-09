package com.assetmanagement.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProfileUpdateView {
    private Stage stage;
    private String currentUsername;

    public ProfileUpdateView() {
        this.currentUsername = Session.getInstance().getUsername();
        this.stage = new Stage();
        initializeUI();
    }

    private void initializeUI() {
        // Create layout for the form
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        // Create form fields
        Label usernameLabel = new Label("Username:");
        TextField usernameField = new TextField();
        usernameField.setDisable(true);

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setDisable(true);

        Label roleLabel = new Label("Role:");
        TextField roleField = new TextField();

        Label passwordLabel = new Label("New Password:");
        PasswordField passwordField = new PasswordField();

        Label confirmPasswordLabel = new Label("Confirm Password:");
        PasswordField confirmPasswordField = new PasswordField();

        // Fetch user data from the database
        loadUserData(usernameField, emailField, roleField);

        // Add fields to the grid
        grid.add(usernameLabel, 0, 0);
        grid.add(usernameField, 1, 0);
        grid.add(emailLabel, 0, 1);
        grid.add(emailField, 1, 1);
        grid.add(roleLabel, 0, 2);
        grid.add(roleField, 1, 2);
        grid.add(passwordLabel, 0, 3);
        grid.add(passwordField, 1, 3);
        grid.add(confirmPasswordLabel, 0, 4);
        grid.add(confirmPasswordField, 1, 4);

        // Create Save button
        Button saveButton = new Button("Save Changes");
        saveButton.setOnAction(e -> saveUserData(roleField.getText(), passwordField.getText(), confirmPasswordField.getText()));
        grid.add(saveButton, 1, 5);

        // Set up the stage
        Scene scene = new Scene(grid, 400, 350);
        stage.setScene(scene);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Update Profile");
        stage.showAndWait();
    }

    private void loadUserData(TextField usernameField, TextField emailField, TextField roleField) {
        try {
            // Replace with your actual database connection details
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/asset_management_software", "root", "root");

            String query = "SELECT username, email, role FROM users WHERE username = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, currentUsername);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                usernameField.setText(resultSet.getString("username"));
                emailField.setText(resultSet.getString("email"));
                roleField.setText(resultSet.getString("role"));
            }

            statement.close();
            connection.close();
        } catch (Exception e) {
            showAlert("Error", "Failed to load user data: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void saveUserData(String role, String newPassword, String confirmPassword) {
        if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
            showAlert("Validation Error", "Password fields cannot be empty.", Alert.AlertType.WARNING);
            return;
        }

        
        if (!newPassword.equals(confirmPassword)) {
            showAlert("Validation Error", "Passwords do not match.", Alert.AlertType.WARNING);
            return;
        }

        try {
            // Replace with your actual database connection details
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/asset_management_software", "root", "root");

            String query = "UPDATE users SET role = ?, password = ? WHERE username = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, role);
            statement.setString(2, newPassword);
            statement.setString(3, currentUsername);

            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
                showAlert("Success", "Profile updated successfully!", Alert.AlertType.INFORMATION);
            } else {
                showAlert("Error", "Profile update failed. Please try again.", Alert.AlertType.ERROR);
            }

            statement.close();
            connection.close();
            stage.close(); // Close the profile update window after saving
        } catch (Exception e) {
            showAlert("Error", "Failed to update profile: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void showAlert(String title, String message, Alert.AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
