package com.assetmanagement.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import com.assetmanagement.dao.AssetDAO;
import com.assetmanagement.model.Asset;

public class CreateAsset {
    private AssetDAO assetDAO = new AssetDAO();
    private AssetView assetView = new AssetView();
    private TextField nameField = new TextField();
    private TextField typeField = new TextField();
    private ComboBox<String> statusComboBox = new ComboBox<>();
    private TextField assignedToField = new TextField();

    private Stage stage;
    private ReadAsset readAsset = new ReadAsset(); // Declare an instance variable

    public CreateAsset() {
        stage = new Stage(); // Initialize the stage
        initializeUI();
    }

    private void initializeUI() {
        // Create layout for the form
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setStyle("-fx-background-color: #f0f4f8; -fx-border-radius: 10; -fx-background-radius: 10;");

        // Create form fields with improved styling
        Label nameLabel = new Label("Name:");
        nameLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        Label typeLabel = new Label("Type:");
        typeLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        Label statusLabel = new Label("Status:");
        statusLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        Label assignedToLabel = new Label("Assigned To:");
        assignedToLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        // Style the text fields and combo box
        nameField.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 5; -fx-border-color: #ddd;");
        typeField.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 5; -fx-border-color: #ddd;");
        statusComboBox.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 5; -fx-border-color: #ddd;");
        assignedToField.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 5; -fx-border-color: #ddd;");

        // Add fields to the grid
        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(typeLabel, 0, 1);
        grid.add(typeField, 1, 1);
        grid.add(statusLabel, 0, 2);
        grid.add(statusComboBox, 1, 2);
        grid.add(assignedToLabel, 0, 3);
        grid.add(assignedToField, 1, 3);

        // Populate status options
        statusComboBox.getItems().addAll("Available", "In Use", "Under Maintenance");

        // Create Save button with custom styling
        Button saveButton = new Button("Save");
        saveButton.setStyle(
            "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 5; -fx-font-weight: bold; -fx-cursor: hand;"
        );
        saveButton.setOnMouseEntered(e -> saveButton.setStyle(
            "-fx-background-color: #45A049; -fx-text-fill: white; -fx-background-radius: 5; -fx-font-weight: bold; -fx-cursor: hand;"
        ));
        saveButton.setOnMouseExited(e -> saveButton.setStyle(
            "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 5; -fx-font-weight: bold; -fx-cursor: hand;"
        ));
        saveButton.setOnAction(e ->{
        	createAsset(); 
        	stage.close();
        });

        // Create Cancel button with custom styling
        Button cancelButton = new Button("Cancel");
        cancelButton.setStyle(
            "-fx-background-color: #f44336; -fx-text-fill: white; -fx-background-radius: 5; -fx-font-weight: bold; -fx-cursor: hand;"
        );
        cancelButton.setOnMouseEntered(e -> cancelButton.setStyle(
            "-fx-background-color: #d32f2f; -fx-text-fill: white; -fx-background-radius: 5; -fx-font-weight: bold; -fx-cursor: hand;"
        ));
        cancelButton.setOnMouseExited(e -> cancelButton.setStyle(
            "-fx-background-color: #f44336; -fx-text-fill: white; -fx-background-radius: 5; -fx-font-weight: bold; -fx-cursor: hand;"
        ));
        cancelButton.setOnAction(e -> stage.close());

        saveButton.setPrefWidth(140); // Set preferred width for a bigger button
        saveButton.setPrefHeight(25);
        cancelButton.setPrefWidth(140); // Set preferred width for a bigger button
        cancelButton.setPrefHeight(25);
        
        // Add buttons to a horizontal box
        HBox buttonBox = new HBox(15, saveButton, cancelButton); // Spacing between buttons
        buttonBox.setPadding(new Insets(20, 0, 0, 0)); // Padding at the top
        buttonBox.setStyle("-fx-alignment: center;"); // Center the buttons
        

        // Add the button box to the grid
        grid.add(buttonBox, 1, 4);

        // Set up the stage with improved styling
        Scene scene = new Scene(grid, 400, 350);
        stage.setScene(scene);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Create Asset");
        stage.showAndWait();
    }



    private void createAsset() {
        String name = nameField.getText();
        String type = typeField.getText();
        String status = statusComboBox.getValue();
        String assignedTo = assignedToField.getText();

        Asset newAsset = new Asset(name, type, status, assignedTo);
        assetDAO.createAsset(newAsset);
        readAsset.loadAssets();
        System.out.println("Asset created successfully");
    }
}
