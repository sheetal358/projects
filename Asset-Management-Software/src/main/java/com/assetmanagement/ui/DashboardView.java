package com.assetmanagement.ui;

import com.assetmanagement.util.ReportGenerator;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.effect.DropShadow;

public class DashboardView extends Application {

    private AssetView assetView;
    private ReadAsset readAsset; // Declare an instance variable
    Stage primaryStage;
    @Override
    public void start(Stage primaryStage) {
    	this.primaryStage = primaryStage;
        this.assetView = new AssetView();
        this.readAsset = new ReadAsset();

        primaryStage.setMaximized(true);
        primaryStage.setTitle("Asset Management Dashboard");

        BorderPane borderPane = createMainLayout();

        Scene scene = new Scene(borderPane);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private BorderPane createMainLayout() {
        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color: #f4f4f4;");

        Label titleLabel = createTitleLabel();
        ImageView profileIcon = createProfileIcon();

        HBox topBox = createTopBox(titleLabel, profileIcon);
        VBox menuBar = createMenuBar(borderPane);

        borderPane.setTop(topBox);
        borderPane.setLeft(menuBar);

        return borderPane;
    }

    private Label createTitleLabel() {
        Label titleLabel = new Label("Asset Management Software");
        titleLabel.setFont(Font.font("Arial", 45));
        titleLabel.setTextFill(Color.DARKBLUE);
        return titleLabel;
    }

    private HBox createTopBox(Label titleLabel, ImageView profileIcon) {
        HBox topBox = new HBox();
        topBox.setPadding(new Insets(10));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        topBox.getChildren().addAll(titleLabel, spacer, profileIcon);
        return topBox;
    }

    private ImageView createProfileIcon() {
        Image profileImage = new Image(System.getProperty("user.dir") + "/src/main/resources/icons/create-user.png");
        ImageView profileIcon = new ImageView(profileImage);
        profileIcon.setFitHeight(50);
        profileIcon.setFitWidth(50);
        profileIcon.setOnMouseClicked(event -> openProfileUpdateView());
        return profileIcon;
    }

    private void openProfileUpdateView() {
        new ProfileUpdateView(); // Replace with actual implementation of ProfileUpdateView
    }

    private VBox createMenuBar(BorderPane borderPane) {
        VBox menuBar = new VBox(5);
        menuBar.setPadding(new Insets(10));
        menuBar.setStyle("-fx-background-color: #2E2E2E;");

        VBox userMenu = createUserMenu(borderPane);
        VBox assetsMenu = createAssetsMenu(borderPane);
        VBox reportsMenu = createReportsMenu(borderPane);
        VBox logoutMenu = createLogoutMenu(borderPane);

        menuBar.getChildren().addAll(userMenu, assetsMenu, reportsMenu, logoutMenu);
        return menuBar;
    }

    private VBox createUserMenu(BorderPane borderPane) {
        Button createUserButton = createMenuButton("Create User", borderPane);
        Button deleteUserButton = createMenuButton("Delete User", borderPane);
        return new VBox(5, createUserButton, deleteUserButton);
    }

    private VBox createAssetsMenu(BorderPane borderPane) {
        Button createAssetButton = createMenuButton("Create Asset", borderPane);
        Button readAssetButton = createMenuButton("Read Assets", borderPane);
        Button updateAssetButton = createMenuButton("Update Asset", borderPane);
        Button deleteAssetButton = createMenuButton("Delete Asset", borderPane);

        createAssetButton.setOnAction(e -> new CreateAsset());
        
        readAssetButton.setOnAction(e ->showAssetView(borderPane));
        
        updateAssetButton.setOnAction(e -> new UpdateAsset(readAsset.assetTableView.getSelectionModel().getSelectedItem()));
        deleteAssetButton.setOnAction(e -> new DeleteAsset(readAsset.assetTableView.getSelectionModel().getSelectedItem()));

        return new VBox(5, createAssetButton, readAssetButton, updateAssetButton, deleteAssetButton);
    }

    private void showAssetView(BorderPane borderPane) {

        borderPane.setCenter(null);
        VBox assetContent = assetView.getAssetContent();
        borderPane.setCenter(assetContent);
    }

    private VBox createReportsMenu(BorderPane borderPane) {
        Button generateReportButton = createMenuButton("Reports", borderPane);
        
        generateReportButton.setOnAction(e -> {
            borderPane.setCenter(null); // Clear any existing content.
            ReportView reportView = new ReportView();
           // reportView.start(primaryStage);
            VBox reportContent = reportView.getReportContent(); // Assume this method returns the content.
            borderPane.setCenter(reportContent);
        });
        
        return new VBox(5, generateReportButton);
    }

    private VBox createLogoutMenu(BorderPane borderPane) {
        Button logoutButton = createMenuButton("Logout", borderPane);
        logoutButton.setOnAction(event -> {
            Logout logout = new Logout(); // Create a Logout instance
            logout.performLogout(primaryStage); // Call performLogout method
        });
        return new VBox(5, logoutButton);
    }

    private Button createMenuButton(String text, BorderPane borderPane) {
        Button button = new Button(text);
        button.setPrefHeight(45);
        button.setPrefWidth(250);
        button.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        button.setOnMouseEntered(e -> applyHoverEffect(button));
        button.setOnMouseExited(e -> removeHoverEffect(button));
        button.setOnAction(e -> handleButtonClick(button, borderPane));
        return button;
    }

    private void applyHoverEffect(Button button) {
        button.setStyle("-fx-background-color: #45A049; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        button.setEffect(new DropShadow());
    }

    private void removeHoverEffect(Button button) {
        button.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        button.setEffect(null);
    }

    private void handleButtonClick(Button button, BorderPane borderPane) {
        button.setStyle("-fx-background-color: #F44336; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        System.out.println(button.getText() + " clicked");

        VBox content = new VBox();
        Label label = new Label(button.getText() + " Section");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        content.getChildren().add(label);
        content.setPadding(new Insets(20));
        content.setStyle("-fx-background-color: #F5F5F5;");
        borderPane.setCenter(content);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
