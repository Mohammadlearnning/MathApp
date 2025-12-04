package com.example.mathapp.model;

public class User {
    private int userId;
    private String username;
    private String password;
    private int totalScore;
    private String createdAt;
    private boolean isAdmin; // <--- إضافة الحقل الجديد

    // Constructors
    public User() {}

    public User(String username, String password, int totalScore, String createdAt, boolean isAdmin) {
        this.username = username;
        this.password = password;
        this.totalScore = totalScore;
        this.createdAt = createdAt;
        this.isAdmin = isAdmin;
    }

    // Getters and Setters
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public int getTotalScore() { return totalScore; }
    public void setTotalScore(int totalScore) { this.totalScore = totalScore; }
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    public boolean isAdmin() { return isAdmin; } // <--- إضافة الـ Getter
    public void setAdmin(boolean admin) { isAdmin = admin; } // <--- إضافة الـ Setter
}