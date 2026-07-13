package com.wellness360.controllers;

import com.wellness360.UserSession;
import com.wellness360.db.DBConnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.sql.*;

public class ActivityController {

    @FXML private TextField stepsField;
    @FXML private TextField workoutField;
    @FXML private TextField heartRateField;
    @FXML private TextField weightField;
    @FXML private Label bmiLabel;
    @FXML private Label messageLabel;

    @FXML
    public void saveActivity() {
        try {
            int steps = Integer.parseInt(stepsField.getText());
            int workout = Integer.parseInt(workoutField.getText());
            int heartRate = Integer.parseInt(heartRateField.getText());
            double weight = Double.parseDouble(weightField.getText());

            // BMI Calculation (using height from user profile — default 1.65m if not set)
            double height = 1.65;
            double bmi = weight / (height * height);
            String bmiCategory;
            if(bmi < 18.5) bmiCategory = "Underweight";
            else if(bmi < 25) bmiCategory = "Normal";
            else if(bmi < 30) bmiCategory = "Overweight";
            else bmiCategory = "Obese";

            bmiLabel.setText(String.format("Your BMI: %.1f (%s)", bmi, bmiCategory));

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO activity_log (user_id, date, steps, workout_minutes, heart_rate, weight) VALUES (?, CURDATE(), ?, ?, ?, ?)"
            );
            ps.setInt(1, UserSession.getUser().getId());
            ps.setInt(2, steps);
            ps.setInt(3, workout);
            ps.setInt(4, heartRate);
            ps.setDouble(5, weight);
            ps.executeUpdate();

            messageLabel.setStyle("-fx-text-fill: green;");
            messageLabel.setText("Activity saved successfully!");

        } catch(NumberFormatException e) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Please enter valid numbers!");
        } catch(Exception e) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Error saving activity!");
            e.printStackTrace();
        }
    }

    @FXML
    public void goBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/wellness360/dashboard-view.fxml"));
            Stage stage = (Stage) stepsField.getScene().getWindow();
            stage.setScene(new Scene(loader.load(), 700, 600));
        } catch(Exception e) { e.printStackTrace(); }
    }
}