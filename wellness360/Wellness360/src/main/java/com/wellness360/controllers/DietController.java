package com.wellness360.controllers;

import com.wellness360.UserSession;
import com.wellness360.db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.sql.*;

public class DietController {

    @FXML private Label goalLabel;
    @FXML private ListView<String> dietList;
    @FXML private TextField foodField;
    @FXML private TextField calorieField;
    @FXML private Label totalCaloriesLabel;
    @FXML private Label messageLabel;

    @FXML
    public void initialize() {
        String goal = UserSession.getUser().getFitnessGoal();
        goalLabel.setText("Your Goal: " + goal);
        loadDietPlan(goal);
        loadTodayCalories();
    }

    private void loadDietPlan(String goal) {
        ObservableList<String> items = FXCollections.observableArrayList();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT meal_type, food_item, calories FROM diet_plans WHERE health_goal = ?"
            );
            ps.setString(1, goal);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                items.add(rs.getString("meal_type") + ": " + rs.getString("food_item") +
                        " (" + rs.getInt("calories") + " cal)");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        dietList.setItems(items);
    }

    private void loadTodayCalories() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT SUM(calories) as total FROM user_calorie_log WHERE user_id = ? AND date = CURDATE()"
            );
            ps.setInt(1, UserSession.getUser().getId());
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                int total = rs.getInt("total");
                totalCaloriesLabel.setText("Today's total calories logged: " + total + " cal");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void logFood() {
        String food = foodField.getText();
        String calText = calorieField.getText();

        if(food.isEmpty() || calText.isEmpty()) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Please enter food and calories!");
            return;
        }

        try {
            int calories = Integer.parseInt(calText);
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO user_calorie_log (user_id, date, food_item, calories) VALUES (?, CURDATE(), ?, ?)"
            );
            ps.setInt(1, UserSession.getUser().getId());
            ps.setString(2, food);
            ps.setInt(3, calories);
            ps.executeUpdate();

            messageLabel.setStyle("-fx-text-fill: green;");
            messageLabel.setText("Food logged successfully!");
            foodField.clear();
            calorieField.clear();
            loadTodayCalories();
        } catch(Exception e) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Error logging food!");
        }
    }

    @FXML
    public void goBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/wellness360/dashboard-view.fxml"));
            Stage stage = (Stage) goalLabel.getScene().getWindow();
            stage.setScene(new Scene(loader.load(), 700, 600));
        } catch(Exception e) { e.printStackTrace(); }
    }
}