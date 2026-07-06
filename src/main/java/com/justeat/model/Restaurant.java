package com.justeat.model;

import java.sql.Timestamp;

/*
 * ==========================================================
 * Class Name : Restaurant
 * Purpose    : Model class for Restaurant table
 * ==========================================================
 */
public class Restaurant {

    // Restaurant ID
    private int restaurantId;

    // Restaurant Name
    private String restaurantName;

    // Restaurant Image URL
    private String imageUrl;

    // Cuisine Type
    private String cuisineType;

    // Restaurant Address
    private String address;

    // Contact Number
    private String phone;

    // Restaurant Rating
    private double rating;

    // Estimated Delivery Time
    private int deliveryTime;

    // Restaurant Status
    private boolean active;

    // Record Creation Time
    private Timestamp createdAt;

    // Default Constructor
    public Restaurant() {

    }

    // Parameterized Constructor
    public Restaurant(int restaurantId, String restaurantName,
            String imageUrl, String cuisineType, String address,
            String phone, double rating, int deliveryTime,
            boolean active, Timestamp createdAt) {

        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.address = address;
        this.phone = phone;
        this.rating = rating;
        this.deliveryTime = deliveryTime;
        this.active = active;
        this.createdAt = createdAt;
    }

    // Getter and Setter Methods

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getDeliveryTime() {
        return deliveryTime;
    }

    public void setDeliveryTime(int deliveryTime) {
        this.deliveryTime = deliveryTime;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Restaurant [restaurantId=" + restaurantId
                + ", restaurantName=" + restaurantName
                + ", imageUrl=" + imageUrl
                + ", cuisineType=" + cuisineType
                + ", address=" + address
                + ", phone=" + phone
                + ", rating=" + rating
                + ", deliveryTime=" + deliveryTime
                + ", active=" + active
                + ", createdAt=" + createdAt + "]";
    }
}