package com.wellness360.dao;

import com.wellness360.db.DBConnection;
import com.wellness360.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    public boolean registerUser(User user){
        String query = "INSERT INTO users(name, email, password, age, gender, fitness_goal)VALUES(?, ?, ?, ?, ?, ?)";
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setInt(4, user.getAge());
            ps.setString(5, user.getGender());
            ps.setString(6, user.getFitnessGoal());
            int rows = ps.executeUpdate();
            return rows > 0;
        }catch (Exception e) {
            System.out.println("Register Error: " + e.getMessage());
            return false;
        }
    }

    public User LoginUser(String email, String password){
        String query = "SELECT * FROM users WHERE email = ? AND password = ?";
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return new User(
                   rs.getString("name"),
                   rs.getString("email"),
                   rs.getString("password"),
                   rs.getInt("age"),
                   rs.getString("gender"),
                   rs.getString("fitness_goal")
                );
            }

        }catch (Exception e){
            System.out.println("Login Error: " + e.getMessage());
        }
        return null;
    }

}
