package com.justeat.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.justeat.DBUtil.DBConnection;
import com.justeat.dao.RestaurantDAO;
import com.justeat.model.Restaurant;

/*
 * ==========================================================
 * Class Name : RestaurantDAOImpl
 * Purpose    : Implements all RestaurantDAO methods
 * ==========================================================
 */

public class RestaurantDAOImpl implements RestaurantDAO {

    // ==========================================================
    // Add Restaurant
    // ==========================================================

    @Override
    public int addRestaurant(Restaurant restaurant) {

        String query = "INSERT INTO restaurant (restaurant_name, image_url, address, phone, cuisine, rating, delivery_time, is_active) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        int result = 0;

        try (

                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);

        ) {

            preparedStatement.setString(1, restaurant.getRestaurantName());
            preparedStatement.setString(2, restaurant.getImageUrl());
            preparedStatement.setString(3, restaurant.getAddress());
            preparedStatement.setString(4, restaurant.getPhone());
            preparedStatement.setString(5, restaurant.getCuisineType());
            preparedStatement.setDouble(6, restaurant.getRating());
            preparedStatement.setInt(7, restaurant.getDeliveryTime());
            preparedStatement.setBoolean(8, restaurant.isActive());

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;

    }

    // ==========================================================
    // Get Restaurant By ID
    // ==========================================================

    @Override
    public Restaurant getRestaurantById(int restaurantId) {

        String query = "SELECT * FROM restaurant WHERE restaurant_id=?";

        Restaurant restaurant = null;

        try (

                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);

        ) {

            preparedStatement.setInt(1, restaurantId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                restaurant = new Restaurant();

                restaurant.setRestaurantId(resultSet.getInt("restaurant_id"));
                restaurant.setRestaurantName(resultSet.getString("restaurant_name"));
                restaurant.setImageUrl(resultSet.getString("image_url"));
                restaurant.setAddress(resultSet.getString("address"));
                restaurant.setPhone(resultSet.getString("phone"));
                restaurant.setCuisineType(resultSet.getString("cuisine"));
                restaurant.setRating(resultSet.getDouble("rating"));
                restaurant.setDeliveryTime(resultSet.getInt("delivery_time"));
                restaurant.setActive(resultSet.getBoolean("is_active"));

            }

            resultSet.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return restaurant;

    }

    // ==========================================================
    // Get All Restaurants
    // ==========================================================

    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> restaurantList = new ArrayList<>();

        String query = "SELECT * FROM restaurant";

        try (

                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);

                ResultSet resultSet =
                        preparedStatement.executeQuery();

        ) {

            while (resultSet.next()) {

                Restaurant restaurant = new Restaurant();

                restaurant.setRestaurantId(resultSet.getInt("restaurant_id"));
                restaurant.setRestaurantName(resultSet.getString("restaurant_name"));
                restaurant.setImageUrl(resultSet.getString("image_url"));
                restaurant.setAddress(resultSet.getString("address"));
                restaurant.setPhone(resultSet.getString("phone"));
                restaurant.setCuisineType(resultSet.getString("cuisine"));
                restaurant.setRating(resultSet.getDouble("rating"));
                restaurant.setDeliveryTime(resultSet.getInt("delivery_time"));
                restaurant.setActive(resultSet.getBoolean("is_active"));

                restaurantList.add(restaurant);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return restaurantList;

    }

    // ==========================================================
    // Search Restaurant
    // ==========================================================

    @Override
    public List<Restaurant> searchRestaurant(String keyword) {

        List<Restaurant> restaurantList = new ArrayList<>();

        String query =
                "SELECT * FROM restaurant WHERE restaurant_name LIKE ? OR cuisine LIKE ?";

        try (

                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);

        ) {

            preparedStatement.setString(1, "%" + keyword + "%");
            preparedStatement.setString(2, "%" + keyword + "%");

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                Restaurant restaurant = new Restaurant();

                restaurant.setRestaurantId(resultSet.getInt("restaurant_id"));
                restaurant.setRestaurantName(resultSet.getString("restaurant_name"));
                restaurant.setImageUrl(resultSet.getString("image_url"));
                restaurant.setAddress(resultSet.getString("address"));
                restaurant.setPhone(resultSet.getString("phone"));
                restaurant.setCuisineType(resultSet.getString("cuisine"));
                restaurant.setRating(resultSet.getDouble("rating"));
                restaurant.setDeliveryTime(resultSet.getInt("delivery_time"));
                restaurant.setActive(resultSet.getBoolean("is_active"));

                restaurantList.add(restaurant);

            }

            resultSet.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return restaurantList;

    }

    // ==========================================================
    // Update Restaurant
    // ==========================================================

    @Override
    public int updateRestaurant(Restaurant restaurant) {

        String query = "UPDATE restaurant SET restaurant_name=?, image_url=?, address=?, phone=?, cuisine=?, rating=?, delivery_time=?, is_active=? WHERE restaurant_id=?";

        int result = 0;

        try (

                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);

        ) {

            preparedStatement.setString(1, restaurant.getRestaurantName());
            preparedStatement.setString(2, restaurant.getImageUrl());
            preparedStatement.setString(3, restaurant.getAddress());
            preparedStatement.setString(4, restaurant.getPhone());
            preparedStatement.setString(5, restaurant.getCuisineType());
            preparedStatement.setDouble(6, restaurant.getRating());
            preparedStatement.setInt(7, restaurant.getDeliveryTime());
            preparedStatement.setBoolean(8, restaurant.isActive());
            preparedStatement.setInt(9, restaurant.getRestaurantId());

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;

    }

    // ==========================================================
    // Delete Restaurant
    // ==========================================================

    @Override
    public int deleteRestaurant(int restaurantId) {

        String query = "DELETE FROM restaurant WHERE restaurant_id=?";

        int result = 0;

        try (

                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);

        ) {

            preparedStatement.setInt(1, restaurantId);

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;

    }

}