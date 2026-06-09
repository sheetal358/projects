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

public class UpdateAsset {
    private AssetDAO assetDAO = new AssetDAO();
    private AssetView assetView = new AssetView();
    private TextField nameField = new TextField();
    private TextField typeField = new TextField();
    private ComboBox<String> statusComboBox = new ComboBox<>();
    private TextField assignedToField = new TextField();

    private Stage stage;
    private Asset selectedAsset;
    private ReadAsset readAsset = new ReadAsset(); // Declare an instance variable

    public UpdateAsset(Asset selectedAsset) {
        this.selectedAsset = selectedAsset;
        if (this.selectedAsset != null) {
            this.stage = new Stage(); // Initialize the stage only if an asset is selected
            initializeUI();
        } else {
            showAlert("Selection Required", "Please select an asset to update.");
        }
    }

    // Method to initialize the UI
    private void initializeUI() {
        GridPane grid = createGridPane();
        configureFormFields(grid);
        configureButtons(grid);
        setupStage(grid);
    }

    // Method to create and configure the GridPane layout
    private GridPane createGridPane() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setStyle("-fx-background-color: #f0f4f8; -fx-border-radius: 10; -fx-background-radius: 10;");
        return grid;
    }

    // Method to configure the form fields and add them to the grid
    private void configureFormFields(GridPane grid) {
        Label nameLabel = new Label("Name:");
        nameLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        Label typeLabel = new Label("Type:");
        typeLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        Label statusLabel = new Label("Status:");
        statusLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        Label assignedToLabel = new Label("Assigned To:");
        assignedToLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        nameField.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 5; -fx-border-color: #ddd;");
        typeField.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 5; -fx-border-color: #ddd;");
        statusComboBox.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 5; -fx-border-color: #ddd;");
        assignedToField.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 5; -fx-border-color: #ddd;");

        statusComboBox.getItems().addAll("Available", "In Use", "Under Maintenance");

        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(typeLabel, 0, 1);
        grid.add(typeField, 1, 1);
        grid.add(statusLabel, 0, 2);
        grid.add(statusComboBox, 1, 2);
        grid.add(assignedToLabel, 0, 3);
        grid.add(assignedToField, 1, 3);

        // Pre-fill fields with the selected asset's data
        nameField.setText(selectedAsset.getName());
        typeField.setText(selectedAsset.getType());
        statusComboBox.setValue(selectedAsset.getStatus());
        assignedToField.setText(selectedAsset.getAssignedTo());
    }

    // Method to configure the buttons and add them to the grid
    private void configureButtons(GridPane grid) {
        Button saveButton = createButton("Save", "#4CAF50", "#45A049");
        saveButton.setOnAction(e -> {
            updateAsset();
            stage.close();
        });

        Button cancelButton = createButton("Cancel", "#f44336", "#d32f2f");
        cancelButton.setOnAction(e -> stage.close());

        HBox buttonBox = new HBox(15, saveButton, cancelButton);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));
        buttonBox.setStyle("-fx-alignment: center;");

        grid.add(buttonBox, 1, 4);
    }

    // Method to create a button with custom styling
    private Button createButton(String text, String backgroundColor, String hoverColor) {
        Button button = new Button(text);
        button.setStyle(
                String.format("-fx-background-color: %s; -fx-text-fill: white; -fx-background-radius: 5; -fx-font-weight: bold; -fx-cursor: hand;", backgroundColor)
        );
        button.setOnMouseEntered(e -> button.setStyle(
                String.format("-fx-background-color: %s; -fx-text-fill: white; -fx-background-radius: 5; -fx-font-weight: bold; -fx-cursor: hand;", hoverColor)
        ));
        button.setOnMouseExited(e -> button.setStyle(
                String.format("-fx-background-color: %s; -fx-text-fill: white; -fx-background-radius: 5; -fx-font-weight: bold; -fx-cursor: hand;", backgroundColor)
        ));
        button.setPrefWidth(140);
        button.setPrefHeight(25);
        return button;
    }

    // Method to set up the stage and display the UI
    private void setupStage(GridPane grid) {
        Scene scene = new Scene(grid, 400, 350);
        stage.setScene(scene);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Update Asset");
        stage.showAndWait();
    }

    // Method to show an alert with a given title and message
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Method to update the selected asset
    private void updateAsset() {
        selectedAsset.setName(nameField.getText());
        selectedAsset.setType(typeField.getText());
        selectedAsset.setStatus(statusComboBox.getValue());
        selectedAsset.setAssignedTo(assignedToField.getText());
        assetDAO.updateAsset(selectedAsset);
        readAsset.loadAssets();
    }
}
