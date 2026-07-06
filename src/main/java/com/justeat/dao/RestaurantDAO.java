package com.justeat.dao;

import java.util.List;

import com.justeat.model.Restaurant;

/*
 * ==========================================================
 * Interface Name : RestaurantDAO
 * Purpose        : Declares all Restaurant database methods
 * ==========================================================
 */

public interface RestaurantDAO {

    /*
     * ==========================================================
     * Add New Restaurant
     * ==========================================================
     */
    int addRestaurant(Restaurant restaurant);

    /*
     * ==========================================================
     * Get Restaurant By ID
     * ==========================================================
     */
    Restaurant getRestaurantById(int restaurantId);

    /*
     * ==========================================================
     * Get All Restaurants
     * ==========================================================
     */
    List<Restaurant> getAllRestaurants();

    /*
     * ==========================================================
     * Search Restaurant
     * ==========================================================
     */
    List<Restaurant> searchRestaurant(String keyword);

    /*
     * ==========================================================
     * Update Restaurant
     * ==========================================================
     */
    int updateRestaurant(Restaurant restaurant);

    /*
     * ==========================================================
     * Delete Restaurant
     * ==========================================================
     */
    int deleteRestaurant(int restaurantId);

}