package com.justeat.model;

import java.sql.Timestamp;

/*
 * ==========================================================
 * Class Name : User
 * Purpose    : Model class that represents the user table
 * ==========================================================
 */
public class User {

    // Unique ID of the user (Primary Key)
    private int userId;

    // Full name of the user
    private String fullName;

    // Email address
    private String email;

    // Mobile number
    private String phone;

    // Login password
    private String password;

    // Delivery address
    private String address;

    // Account creation date and time
    private Timestamp createdAt;

    // Default Constructor
    public User() {

    }

    // Parameterized Constructor (without createdAt)
    public User(String fullName, String email, String phone, String password, String address) {
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.address = address;
    }

    // Parameterized Constructor (with all fields)
    public User(int userId, String fullName, String email, String phone,
                String password, String address, Timestamp createdAt) {

        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.address = address;
        this.createdAt = createdAt;
    }

    // Getter for userId
    public int getUserId() {
        return userId;
    }

    // Setter for userId
    public void setUserId(int userId) {
        this.userId = userId;
    }

    // Getter for fullName
    public String getFullName() {
        return fullName;
    }

    // Setter for fullName
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    // Getter for email
    public String getEmail() {
        return email;
    }

    // Setter for email
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter for phone
    public String getPhone() {
        return phone;
    }

    // Setter for phone
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Getter for password
    public String getPassword() {
        return password;
    }

    // Setter for password
    public void setPassword(String password) {
        this.password = password;
    }

    // Getter for address
    public String getAddress() {
        return address;
    }

    // Setter for address
    public void setAddress(String address) {
        this.address = address;
    }

    // Getter for createdAt
    public Timestamp getCreatedAt() {
        return createdAt;
    }

    // Setter for createdAt
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    // toString() method
    @Override
    public String toString() {
        return "User [userId=" + userId +
                ", fullName=" + fullName +
                ", email=" + email +
                ", phone=" + phone +
                ", password=" + password +
                ", address=" + address +
                ", createdAt=" + createdAt + "]";
    }
}