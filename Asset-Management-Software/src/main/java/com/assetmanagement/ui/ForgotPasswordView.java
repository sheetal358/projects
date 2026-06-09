package com.assetmanagement.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.assetmanagement.util.Message;

public class ForgotPasswordView extends Application {
	
	 Message message = new Message();
    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/asset_management_software"; // Replace with your database URL
    private static final String USER = "root"; // Replace with your database username
    private static final String PASS = "root"; // Replace with your database password

    private TextField usernameField;
    private TextField securityQuestionField;
    private TextField securityAnswerField;
    private PasswordField passwordField1;
    private PasswordField passwordField2;
    private Label messageLabel;
    private Button resetButton = new Button("Reset Password");
    private Text loginLink = createLoginLink();

    VBox mainLayout = createVBoxPane();
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Forgot Password");
        primaryStage.setMaximized(true);

        // Initialize UI components
        initializeUIComponents();

        // Configure the primary layout and add components
        //VBox mainLayout = createVBoxPane();
        
        // Set up event handlers
       // setupEventHandlers(primaryStage);

        // Create and set the scene on the primary stage
        Scene scene = new Scene(mainLayout, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void initializeUIComponents() {
        usernameField = new TextField();
        securityQuestionField = new TextField();
        securityAnswerField = new TextField();
        passwordField1 = new PasswordField();
        passwordField2 = new PasswordField();
        messageLabel = new Label();

        // Set initial properties for components
       
        usernameField.setStyle("-fx-prompt-text-fill: #888; -fx-background-radius: 10; -fx-border-radius: 10; -fx-padding: 10;");
        usernameField.setPrefWidth(300);
        
        securityQuestionField.setStyle("-fx-prompt-text-fill: #888; -fx-background-radius: 10; -fx-border-radius: 10; -fx-padding: 10;");
        securityQuestionField.setPrefWidth(300);
        securityQuestionField.setEditable(false);
        
        securityAnswerField.setStyle("-fx-prompt-text-fill: #888; -fx-background-radius: 10; -fx-border-radius: 10; -fx-padding: 10;");
        securityAnswerField.setPrefWidth(300);
        
        passwordField1.setStyle("-fx-prompt-text-fill: #888; -fx-background-radius: 10; -fx-border-radius: 10; -fx-padding: 10;");
        passwordField1.setPrefWidth(300);
        passwordField1.setPromptText("Enter Password");
        
        passwordField2.setStyle("-fx-prompt-text-fill: #888; -fx-background-radius: 10; -fx-border-radius: 10; -fx-padding: 10;");
        passwordField2.setPrefWidth(300);
        passwordField2.setPromptText("Confirm Password");
        
        resetButton.setStyle("-fx-background-color: #4A90E2; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        resetButton.setPrefWidth(300);
        resetButton
        .setEffect(new DropShadow());
        
        //messageLabel.setFont(Font.font("Arial", 14));
    }

    /*private BorderPane createBorderPane() {
        BorderPane mainLayout = new BorderPane();

        // Centered content area
       GridPane grid = createGridPane();
        mainLayout.setCenter(grid);

        // Background styling
        mainLayout.setStyle("-fx-background-color: #f0f4f8;");

        // Title area at the top
        Text title = new Text("Reset Your Password");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        title.setFill(Color.web("#333"));
        
        VBox titleBox = new VBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(20));
        mainLayout.setTop(titleBox);
        
        return mainLayout;
    }*/

    private VBox createVBoxPane() {
        /*GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(15);
        grid.setHgap(15);
        grid.setAlignment(Pos.CENTER);
        grid.setStyle("-fx-background-color: rgba(255, 255, 255, 0.85); -fx-background-radius: 15;");*/
        
        // Create a VBox for centering the login form
        VBox vbox = new VBox();
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(20);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.85); -fx-background-radius: 15;");

        addComponentsToGrid(vbox);

        return vbox;
    }

    private void addComponentsToGrid(VBox vbox) {
        /*Label usernameLabel = new Label("Username or Email:");
        Label securityQuestionLabel = new Label("Security Question:");
        Label securityAnswerLabel = new Label("Answer:");
        Label passwordNewLabel = new Label("New Password:");
        Label passwordConfirmLabel = new Label("Confirm Password:");*/
       
        
        Label titleLabel = new Label("Reset Your Password");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        //titleLabel.setTextFill(Color.web("#333"));

        // Styling for labels
        /*usernameLabel.setFont(Font.font("Arial", 16));
        securityQuestionLabel.setFont(Font.font("Arial", 16));
        securityAnswerLabel.setFont(Font.font("Arial", 16));
        passwordNewLabel.setFont(Font.font("Arial", 16));
        passwordConfirmLabel.setFont(Font.font("Arial", 16));*/
        
        
       // messageLabel.setTextFill(Color.DARKRED);

        // Button styling
        resetButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        resetButton.setFont(Font.font("Arial", 16));
        resetButton.setPrefWidth(200);

        // Adding components to the grid layout
        /*grid.add(titleLabel, 0, 0);        
        //grid.add(usernameLabel, 0, 1);
        grid.add(usernameField, 1, 1);
        //grid.add(securityQuestionLabel, 0, 2);
        grid.add(securityQuestionField, 1, 2);
        //grid.add(securityAnswerLabel, 0, 3);
        grid.add(securityAnswerField, 1, 3);
        //grid.add(passwordNewLabel, 0, 4);
        grid.add(passwordField1, 1, 4);
        //grid.add(passwordConfirmLabel, 0, 5);
        grid.add(passwordField2, 1, 5);
        grid.add(messageLabel, 1, 6);
        grid.add(resetButton, 1, 7);
        grid.add(loginLink, 1, 8);*/
        
        vbox.getChildren().addAll(titleLabel, usernameField, securityQuestionField, securityAnswerField,  passwordField1, passwordField2, messageLabel, resetButton, loginLink);

        // Add VBox to the root
        mainLayout.getChildren().add(vbox);
        
        /*
         *  grid.add(titleLabel, 0, 0);        
        grid.add(usernameLabel, 0, 0);
        grid.add(usernameField, 1, 0);
        grid.add(securityQuestionLabel, 0, 1);
        grid.add(securityQuestionField, 1, 1);
        grid.add(securityAnswerLabel, 0, 2);
        grid.add(securityAnswerField, 1, 2);
        grid.add(passwordNewLabel, 0, 3);
        grid.add(passwordField1, 1, 3);
        grid.add(passwordConfirmLabel, 0, 4);
        grid.add(passwordField2, 1, 4);
        grid.add(resetButton, 1, 5);
        grid.add(messageLabel, 1, 6);
        grid.add(loginLink, 1, 7);
         */
        
        resetButton.setOnAction(e -> handleResetPassword());
        
        usernameField.setOnAction(e -> {
        	String usernameOrEmail = usernameField.getText();
        	try {
				loadSecurityQuestion(usernameOrEmail);
			} catch (Exception ex) {
				ex.printStackTrace();
			}
        });
    }

    private Text createLoginLink() {
        Text loginLink = new Text("Login to your account");
        loginLink.setFill(Color.BLUE);
        loginLink.setUnderline(true);
        loginLink.setFont(Font.font("Arial", 14));
        loginLink.setOnMouseClicked(event -> {
            messageLabel.setText("Navigate to login page.");
            messageLabel.setTextFill(Color.GREEN);
            message.showTemporaryMessage(messageLabel, 2);
            new LoginView().start(new Stage()); // Launch login view
            ((Stage) messageLabel.getScene().getWindow()).close(); // Close current window
        });
        return loginLink;
    }


    private void handleResetPassword() {
        // Code to handle password reset logic
    	String usernameOrEmail = usernameField.getText();
        String securityAnswer = securityAnswerField.getText();
        try {
            if (validateSecurityAnswer(usernameOrEmail, securityAnswer)) {
            	String tempPassword = null;
            	if(passwordField1.getText().equals(passwordField2.getText())) {
            	
            		tempPassword = passwordField1.getText();
            	}
            	else {
            		messageLabel.setText("Password not matching");
            	}
                
                updatePassword(usernameOrEmail, tempPassword);
                messageLabel.setText("Use the updated password to login.");
                messageLabel.setTextFill(Color.GREEN);
                message.showTemporaryMessage(messageLabel, 2);
            } else {
                messageLabel.setText("Incorrect answer to the security question.");
                messageLabel.setTextFill(Color.RED);
                message.showTemporaryMessage(messageLabel, 2);
            }
        } catch (ClassNotFoundException | SQLException e1) {
            messageLabel.setText("Error during password reset.");
            messageLabel.setTextFill(Color.RED);
            message.showTemporaryMessage(messageLabel, 2);
            e1.printStackTrace();
        }
    }
    
    private String loadSecurityQuestion(String usernameOrEmail) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver"); // For MySQL
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            String sql = "SELECT security_question FROM users WHERE username = ? OR email = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, usernameOrEmail);
            preparedStatement.setString(2, usernameOrEmail);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getString("security_question");
            }
        }
        return null; // User not found
    }
    
    private boolean validateSecurityAnswer(String usernameOrEmail, String securityAnswer) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver"); // For MySQL
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            String sql = "SELECT security_answer FROM users WHERE username = ? OR email = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, usernameOrEmail);
            preparedStatement.setString(2, usernameOrEmail);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String storedAnswer = resultSet.getString("security_answer");
                return storedAnswer.equals(securityAnswer); // Check if the answer matches
            }
        }
        return false; // User not found or answer does not match
    }
    
    private void updatePassword(String usernameOrEmail, String tempPassword) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver"); // For MySQL
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            String updateSql = "UPDATE users SET password = ? WHERE username = ? OR email = ?";
            PreparedStatement updateStatement = connection.prepareStatement(updateSql);
            updateStatement.setString(1, tempPassword); // Use hashed password in a real application
            updateStatement.setString(2, usernameOrEmail);
            updateStatement.setString(3, usernameOrEmail);
            updateStatement.executeUpdate();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
