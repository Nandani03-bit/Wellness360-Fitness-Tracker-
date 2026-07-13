package com.wellness360.controllers;

import com.wellness360.UserSession;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DashboardController {

    @FXML private Label welcomeLabel;

    @FXML
    public void initialize() {
        if(UserSession.getUser() != null) {
            welcomeLabel.setText("Hello, " + UserSession.getUser().getName() + " 👋");
        }
    }

    private void loadScreen(String fxml, int width, int height) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/wellness360/" + fxml));
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            stage.setScene(new Scene(loader.load(), width, height));
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @FXML public void openDiet() { loadScreen("diet-view.fxml", 600, 600); }
    @FXML public void openYoga() { loadScreen("yoga-view.fxml", 600, 600); }
    @FXML public void openRemedy() { loadScreen("remedy-view.fxml", 600, 600); }
    @FXML public void openActivity() { loadScreen("activity-view.fxml", 600, 600); }
    @FXML public void openSleep() { loadScreen("sleep-view.fxml", 600, 600); }
    @FXML public void openReports() { loadScreen("reports-view.fxml", 700, 600); }

    @FXML
    public void handleLogout() {
        UserSession.clear();
        loadScreen("login-view.fxml", 500, 600);
    }
}