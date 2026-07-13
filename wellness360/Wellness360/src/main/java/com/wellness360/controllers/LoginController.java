package com.wellness360.controllers;

import com.wellness360.UserSession;
import com.wellness360.dao.UserDAO;
import com.wellness360.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    @FXML
    public void handleLogin() {
        String email = emailField.getText();
        String password = passwordField.getText();

        if(email.isEmpty() || password.isEmpty()) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Please fill all fields!");
            return;
        }

        if(!isValidEmail(email)) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Please enter a valid email address!");
            return;
        }

        UserDAO dao = new UserDAO();
        User user = dao.LoginUser(email, password);

        if(user != null) {
            UserSession.setUser(user);
            messageLabel.setStyle("-fx-text-fill: green;");
            messageLabel.setText("Welcome back, " + user.getName() + "!");

            new Thread(() -> {
                try {
                    Thread.sleep(1000);
                    javafx.application.Platform.runLater(() -> {
                        try {
                            FXMLLoader loader = new FXMLLoader(
                                    getClass().getResource("/com/wellness360/dashboard-view.fxml")
                            );
                            Stage stage = (Stage) emailField.getScene().getWindow();
                            stage.setScene(new Scene(loader.load(), 700, 600));
                        } catch(Exception e) {
                            e.printStackTrace();
                        }
                    });
                } catch(InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();

        } else {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Invalid email or password!");
        }
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    }

    @FXML
    public void handleRegister() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/wellness360/register-view.fxml")
            );
            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setScene(new Scene(loader.load(), 500, 750));
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}