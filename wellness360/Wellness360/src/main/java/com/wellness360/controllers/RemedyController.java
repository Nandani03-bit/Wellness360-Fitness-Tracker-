package com.wellness360.controllers;

import com.wellness360.db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import java.sql.*;

public class RemedyController {

    @FXML private ComboBox<String> issueBox;
    @FXML private ListView<String> remedyList;

    @FXML
    public void initialize() {
        issueBox.setItems(FXCollections.observableArrayList(
                "Migraine", "PCOD", "Acne", "Hair Fall", "Digestion"
        ));
    }

    @FXML
    public void loadRemedies() {
        String issue = issueBox.getValue();
        if(issue == null) return;

        ObservableList<String> items = FXCollections.observableArrayList();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT remedy_name, description FROM remedies WHERE issue = ?"
            );
            ps.setString(1, issue);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                items.add("🌿 " + rs.getString("remedy_name") +
                        "\n   " + rs.getString("description"));
            }
        } catch(Exception e) { e.printStackTrace(); }
        remedyList.setItems(items);
    }

    @FXML
    public void goBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/wellness360/dashboard-view.fxml"));
            Stage stage = (Stage) issueBox.getScene().getWindow();
            stage.setScene(new Scene(loader.load(), 700, 600));
        } catch(Exception e) { e.printStackTrace(); }
    }
}