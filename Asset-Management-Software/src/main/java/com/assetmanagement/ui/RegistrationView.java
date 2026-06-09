package com.assetmanagement.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegistrationView extends Application {

    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/asset_management_software"; // Replace with your database URL
    private static final String USER = "root"; // Replace with your database username
    private static final String PASS = "root"; // Replace with your database password

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("User Registration");

        // Create a StackPane for background
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: LIGHTGRAY;");

        // Create a GridPane layout
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10);
        grid.setHgap(10);
        grid.setStyle("-fx-background-color: white; -fx-opacity: 0.9;");

        // Create UI elements for registration
        Label usernameLabel = new Label("Username:");
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username");

        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        
        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");

        Label roleLabel = new Label("Role:");
        ComboBox<String> roleComboBox = new ComboBox<>();
        roleComboBox.getItems().addAll("Admin", "User", "Guest"); // Example roles
        roleComboBox.setValue("User"); // Default value

        // Security Question and Answer
        Label securityQuestionLabel = new Label("Security Question:");
        ComboBox<String> securityQuestionComboBox = new ComboBox<>();
        securityQuestionComboBox.getItems().addAll(
            "What is your pet's name?",
            "What is your father's name?",
            "What city were you born in?"
        );
        
        Label securityAnswerLabel = new Label("Security Answer:");
        TextField securityAnswerField = new TextField();
        securityAnswerField.setPromptText("Enter your answer");

        Button registerButton = new Button("Register");
        Label messageLabel = new Label();
        messageLabel.setTextFill(Color.RED);
        
        // Create 'Login' link
        Text loginLink = new Text("Login to your account");
        loginLink.setFill(Color.BLUE);
        loginLink.setUnderline(true);
        loginLink.setOnMouseClicked(event -> {
            // Handle login action
            messageLabel.setText("Navigate to login page.");
            // Open the login view (implement this functionality)
            new LoginView().start(new Stage()); // Launch login view
            primaryStage.close(); // Optionally close the login window
        });

        // Add elements to the grid
        grid.add(usernameLabel, 0, 0);
        grid.add(usernameField, 1, 0);
        grid.add(passwordLabel, 0, 1);
        grid.add(passwordField, 1, 1);
        grid.add(emailLabel, 0, 2);
        grid.add(emailField, 1, 2);
        grid.add(roleLabel, 0, 3);
        grid.add(roleComboBox, 1, 3);
        grid.add(securityQuestionLabel, 0, 4);
        grid.add(securityQuestionComboBox, 1, 4);
        grid.add(securityAnswerLabel, 0, 5);
        grid.add(securityAnswerField, 1, 5);
        grid.add(registerButton, 1, 6);
        grid.add(messageLabel, 1, 7);
        grid.add(loginLink, 1, 8); // Add registration link

        // Handle register button action
        registerButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();
            String role = roleComboBox.getValue();
            String email = emailField.getText();
            String securityQuestion = securityQuestionComboBox.getValue();
            String securityAnswer = securityAnswerField.getText();

            try {
                if (registerUser(username, password, role, email, securityQuestion, securityAnswer)) {
                    messageLabel.setText("Registration successful!");
                    // Optionally clear fields or redirect to login
                } else {
                    messageLabel.setText("Registration failed. Username might already exist.");
                }
            } catch (ClassNotFoundException e1) {
                e1.printStackTrace();
            }
        });

        // Add grid to the root
        root.getChildren().add(grid);

        // Create the scene and set it on the stage
        Scene scene = new Scene(root, 400, 350);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private boolean registerUser(String username, String password, String role, String email, String securityQuestion, String securityAnswer) throws ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver"); // For MySQL
        try (   
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO users (username, password, role, email, security_question, security_answer) VALUES (?, ?, ?, ?, ?, ?)")) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, role);
            stmt.setString(4, email);
            stmt.setString(5, securityQuestion);
            stmt.setString(6, securityAnswer);
            
            return stmt.executeUpdate() > 0; // Return true if registration was successful
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Return false if there was an error
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
