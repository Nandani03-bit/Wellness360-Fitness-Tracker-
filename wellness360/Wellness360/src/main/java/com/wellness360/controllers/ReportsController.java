package com.wellness360.controllers;

import com.wellness360.UserSession;
import com.wellness360.db.DBConnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.stage.Stage;
import java.sql.*;

public class ReportsController {

    @FXML private BarChart<String, Number> calorieChart;
    @FXML private LineChart<String, Number> sleepChart;

    @FXML
    public void initialize() {
        loadCalorieChart();
        loadSleepChart();
    }

    private void loadCalorieChart() {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Calories");
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT date, SUM(calories) as total FROM user_calorie_log " +
                            "WHERE user_id = ? AND date >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) " +
                            "GROUP BY date ORDER BY date"
            );
            ps.setInt(1, UserSession.getUser().getId());
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                series.getData().add(new XYChart.Data<>(
                        rs.getString("date"), rs.getInt("total")
                ));
            }
        } catch(Exception e) { e.printStackTrace(); }
        calorieChart.getData().add(series);
    }

    private void loadSleepChart() {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Sleep Hours");
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT date, duration_hours FROM sleep_log " +
                            "WHERE user_id = ? AND date >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) " +
                            "ORDER BY date"
            );
            ps.setInt(1, UserSession.getUser().getId());
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                series.getData().add(new XYChart.Data<>(
                        rs.getString("date"), rs.getDouble("duration_hours")
                ));
            }
        } catch(Exception e) { e.printStackTrace(); }
        sleepChart.getData().add(series);
    }

    @FXML
    public void goBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/wellness360/dashboard-view.fxml"));
            Stage stage = (Stage) calorieChart.getScene().getWindow();
            stage.setScene(new Scene(loader.load(), 700, 600));
        } catch(Exception e) { e.printStackTrace(); }
    }
}