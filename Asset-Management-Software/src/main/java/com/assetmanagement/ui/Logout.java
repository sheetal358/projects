package com.assetmanagement.ui;

import javafx.stage.Stage;

public class Logout {

    public void performLogout(Stage currentStage) {
        // Close the current stage (Dashboard)
        currentStage.close();
        
        // Start a new LoginView
        LoginView loginView = new LoginView("Successfully logged out.");
        loginView.start(new Stage());
    }
}
