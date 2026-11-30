package com.example.beershevachesshub;

public class UserProfile {
    public String fullName;
    public String username;
    public String email;

    // בנאי ריק הנדרש ע"י Firebase
    public UserProfile() {
    }

    public UserProfile(String fullName, String username, String email) {
        this.fullName = fullName;
        this.username = username;
        this.email = email;
    }
}