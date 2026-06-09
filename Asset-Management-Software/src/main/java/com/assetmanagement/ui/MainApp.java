package com.assetmanagement.ui;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Launch the LoginView
        new LoginView().start(primaryStage);
    //new AssetView().start(primaryStage);
    	//new ReportView().start(primaryStage);
    	//new DashboardView().start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

