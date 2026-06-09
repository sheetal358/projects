package com.assetmanagement.ui;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.sql.*;

import com.assetmanagement.util.Message;

public class LoginView extends Application {

    private String logoutMessage;
    Message message = new Message();

    public LoginView(String logoutMessage) {
        this.logoutMessage = logoutMessage;
    }

    public LoginView() {
        this.logoutMessage = "";
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Login");
        primaryStage.setMaximized(true);


        // Create a StackPane for background
        StackPane root = new StackPane();;
        root.setStyle(
            "-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #4A90E2, #9013FE);"
        );

        // Create a VBox for centering the login form
        VBox vbox = new VBox();
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(20);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.85); -fx-background-radius: 15;");

        // Create UI elements for login
        Label titleLabel = new Label("Asset Management Login");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        titleLabel.setTextFill(Color.web("#333"));

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username");
        usernameField.setStyle("-fx-prompt-text-fill: #888; -fx-background-radius: 10; -fx-border-radius: 10; -fx-padding: 10;");
        usernameField.setPrefWidth(300);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.setStyle("-fx-prompt-text-fill: #888; -fx-background-radius: 10; -fx-border-radius: 10; -fx-padding: 10;");
        passwordField.setPrefWidth(300);

        Button loginButton = new Button("Login");
        loginButton.setStyle("-fx-background-color: #4A90E2; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        loginButton.setPrefWidth(300);
        loginButton.setEffect(new DropShadow());

        Label messageLabel = new Label();

        // Display logout message if available
        if (!logoutMessage.isEmpty()) {
            messageLabel.setText(logoutMessage);
            messageLabel.setTextFill(Color.GREEN);
            message.showTemporaryMessage(messageLabel, 2); // Show message for 3 seconds
        }

        // Create 'Forgot Password?' and 'Register' links
        Text forgotPasswordLink = new Text("Forgot Password?");
        forgotPasswordLink.setFill(Color.BLUE);
        forgotPasswordLink.setUnderline(true);
        forgotPasswordLink.setOnMouseClicked(event -> {
            messageLabel.setText("Password recovery process initiated.");
            messageLabel.setTextFill(Color.GREEN);
            message.showTemporaryMessage(messageLabel, 2);
            new ForgotPasswordView().start(new Stage());
            primaryStage.close();
        });

        Text registerLink = new Text("Register New User");
        registerLink.setFill(Color.BLUE);
        registerLink.setUnderline(true);
        registerLink.setOnMouseClicked(event -> {
            messageLabel.setText("Navigate to registration page.");
            messageLabel.setTextFill(Color.GREEN);
            message.showTemporaryMessage(messageLabel, 2);
            new RegistrationView().start(new Stage());
            primaryStage.close();
        });

        // Add elements to the VBox
        vbox.getChildren().addAll(titleLabel, usernameField, passwordField, loginButton, messageLabel, forgotPasswordLink, registerLink);

        // Add VBox to the root
        root.getChildren().add(vbox);

        // Create the scene and set it on the stage
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
