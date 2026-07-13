package com.wellness360.controllers;

import com.wellness360.dao.UserDAO;
import com.wellness360.model.User;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegisterController {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private TextField ageField;
    @FXML private ComboBox<String> genderBox;
    @FXML private ComboBox<String> goalBox;
    @FXML private Label messageLabel;

    @FXML
    public void initialize() {
        genderBox.setItems(FXCollections.observableArrayList("Female", "Male", "Other"));
        goalBox.setItems(FXCollections.observableArrayList(
                "Weight Loss", "Muscle Gain", "Balanced Lifestyle", "Stress Relief"
        ));
    }

    @FXML
    public void handleRegister() {
        // Step 1 - get values
        String name = nameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String ageText = ageField.getText();
        String gender = genderBox.getValue();
        String goal = goalBox.getValue();

        // Step 2 - empty check
        if(name.isEmpty() || email.isEmpty() || password.isEmpty() || ageText.isEmpty()) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Please fill all fields!");
            return;
        }

        // Step 3 - email format check
        if(!isValidEmail(email)) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Please enter a valid email (example@gmail.com)!");
            return;
        }

        // Step 4 - gender check
        if(gender == null) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Please select your gender!");
            return;
        }

        // Step 5 - goal check
        if(goal == null) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Please select your fitness goal!");
            return;
        }

        // Step 6 - age number check
        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch(NumberFormatException e) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Please enter a valid age!");
            return;
        }

        // Step 7 - age range check
        if(age < 1 || age > 120) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Age must be between 1 and 120!");
            return;
        }

        // Step 8 - create user and save
        User user = new User(name, email, password, age, gender, goal);
        UserDAO dao = new UserDAO();
        boolean success = dao.registerUser(user);

        // Step 9 - check result
        if(success) {
            messageLabel.setStyle("-fx-text-fill: green;");
            messageLabel.setText("Account created! Redirecting to login...");

            new Thread(() -> {
                try {
                    Thread.sleep(1500);
                    javafx.application.Platform.runLater(() -> {
                        try {
                            FXMLLoader loader = new FXMLLoader(
                                    getClass().getResource("/com/wellness360/login-view.fxml")
                            );
                            Stage stage = (Stage) nameField.getScene().getWindow();
                            stage.setScene(new Scene(loader.load(), 500, 600));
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
            messageLabel.setText("Registration failed! Email may already exist.");
        }
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    }

    @FXML
    public void handleBackToLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/wellness360/login-view.fxml")
            );
            Stage stage = (Stage) nameField.getScene().getWindow();
            stage.setScene(new Scene(loader.load(), 500, 600));
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}