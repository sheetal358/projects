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

public class DeleteAsset {
    private AssetDAO assetDAO = new AssetDAO();
    private AssetView assetView = new AssetView();
    private TextField nameField = new TextField();
    private ReadAsset readAsset = new ReadAsset(); // Declare an instance variable

    private Stage stage;
    private Asset selectedAsset;

    public DeleteAsset(Asset selectedAsset) {
        this.stage = new Stage(); // Initialize the stage
        this.selectedAsset = selectedAsset;

        // Check if an asset is selected before opening the form
        if (this.selectedAsset == null) {
            showAlert("Selection Required", "Please select an asset to delete.");
        } else {
            initializeUI();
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
        Label nameLabel = new Label("Are you sure you want to delete?");
        nameLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        nameField.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 5; -fx-border-color: #ddd;");
        nameField.setDisable(true);

        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 0, 1);

        if (selectedAsset != null) {
            nameField.setText(selectedAsset.getName());
        }
    }

    // Method to configure the buttons and add them to the grid
    private void configureButtons(GridPane grid) {
        Button yesButton = createButton("Yes", "#4CAF50", "#45A049");
        yesButton.setOnAction(e -> {
            deleteAsset();
            stage.close();
        });

        Button noButton = createButton("No", "#f44336", "#d32f2f");
        noButton.setOnAction(e -> stage.close());

        // Create a horizontal box for buttons and add to the grid
        HBox buttonBox = new HBox(15, yesButton, noButton);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));
        buttonBox.setStyle("-fx-alignment: center;");

        grid.add(buttonBox, 0, 4);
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
        stage.setTitle("Delete Asset");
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

    // Method to delete the selected asset
    private void deleteAsset() {
        if (selectedAsset != null) {
            assetDAO.deleteAsset(selectedAsset.getId());
            readAsset.loadAssets();
        }
    }
}
