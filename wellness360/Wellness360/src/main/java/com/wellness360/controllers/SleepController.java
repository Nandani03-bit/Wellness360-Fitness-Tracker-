package com.wellness360.controllers;

import com.wellness360.UserSession;
import com.wellness360.db.DBConnection;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.sql.*;

public class SleepController {

    @FXML private TextField sleepField;
    @FXML private TextField wakeField;
    @FXML private ComboBox<String> qualityBox;
    @FXML private Label durationLabel;
    @FXML private Label messageLabel;

    @FXML
    public void initialize() {
        qualityBox.setItems(FXCollections.observableArrayList("Good", "Average", "Poor"));
    }

    @FXML
    public void saveSleep() {
        String sleepTime = sleepField.getText();
        String wakeTime = wakeField.getText();
        String quality = qualityBox.getValue();

        if(sleepTime.isEmpty() || wakeTime.isEmpty() || quality == null) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Please fill all fields!");
            return;
        }

        try {
            // Calculate duration
            String[] sleepParts = sleepTime.split(":");
            String[] wakeParts = wakeTime.split(":");
            int sleepMins = Integer.parseInt(sleepParts[0]) * 60 + Integer.parseInt(sleepParts[1]);
            int wakeMins = Integer.parseInt(wakeParts[0]) * 60 + Integer.parseInt(wakeParts[1]);
            if(wakeMins < sleepMins) wakeMins += 24 * 60;
            double duration = (wakeMins - sleepMins) / 60.0;

            durationLabel.setText(String.format("You slept %.1f hours. Recommended: 8 hours.", duration));

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO sleep_log (user_id, date, sleep_time, wake_time, duration_hours, quality) VALUES (?, CURDATE(), ?, ?, ?, ?)"
            );
            ps.setInt(1, UserSession.getUser().getId());
            ps.setString(2, sleepTime);
            ps.setString(3, wakeTime);
            ps.setDouble(4, duration);
            ps.setString(5, quality);
            ps.executeUpdate();

            messageLabel.setStyle("-fx-text-fill: green;");
            messageLabel.setText("Sleep logged successfully!");

        } catch(Exception e) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Error! Use HH:MM format.");
        }
    }

    @FXML
    public void goBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/wellness360/dashboard-view.fxml"));
            Stage stage = (Stage) sleepField.getScene().getWindow();
            stage.setScene(new Scene(loader.load(), 700, 600));
        } catch(Exception e) { e.printStackTrace(); }
    }
}