package com.wellness360.model;

public class User {
    private int id;
    private String name;
    private String email;
    private String password;
    private int age;
    private String gender;
    private String fitnessGoal;

    public User(String name, String email, String password, int age, String gender, String fitnessGoal) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.age = age;
        this.gender = gender;
        this.fitnessGoal = fitnessGoal;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getFitnessGoal() { return fitnessGoal; }
}