package com.justeat.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Import DB Connection class
import com.justeat.DBUtil.DBConnection;

// Import DAO Interface
import com.justeat.dao.UserDAO;

// Import Model Class
import com.justeat.model.User;

/*
 * ==========================================================
 * Class Name : UserDAOImpl
 * Purpose    : Implements all methods declared in UserDAO
 * ==========================================================
 */
public class UserDAOImpl implements UserDAO {

    // ----------------------------------------------------
    // Add New User
    // ----------------------------------------------------
    @Override
    public int addUser(User user) {

        String query = "INSERT INTO user(full_name,email,phone,password,address) VALUES(?,?,?,?,?)";

        int result = 0;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setString(1, user.getFullName());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setString(3, user.getPhone());
            preparedStatement.setString(4, user.getPassword());
            preparedStatement.setString(5, user.getAddress());

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;
    }

    // ----------------------------------------------------
    // Get User By ID
    // ----------------------------------------------------
    @Override
    public User getUserById(int userId) {

        String query = "SELECT user_id, full_name, email, phone, password, address, created_at FROM user WHERE user_id=?";

        User user = null;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, userId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                user = new User();

                user.setUserId(resultSet.getInt("user_id"));
                user.setFullName(resultSet.getString("full_name"));
                user.setEmail(resultSet.getString("email"));
                user.setPhone(resultSet.getString("phone"));
                user.setPassword(resultSet.getString("password"));
                user.setAddress(resultSet.getString("address"));
                user.setCreatedAt(resultSet.getTimestamp("created_at"));
            }

            resultSet.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return user;
    }

    // ----------------------------------------------------
    // Get User By Email
    // ----------------------------------------------------
    @Override
    public User getUserByEmail(String email) {

        String query = "SELECT user_id, full_name, email, phone, password, address, created_at FROM user WHERE email=?";

        User user = null;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setString(1, email);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                user = new User();

                user.setUserId(resultSet.getInt("user_id"));
                user.setFullName(resultSet.getString("full_name"));
                user.setEmail(resultSet.getString("email"));
                user.setPhone(resultSet.getString("phone"));
                user.setPassword(resultSet.getString("password"));
                user.setAddress(resultSet.getString("address"));
                user.setCreatedAt(resultSet.getTimestamp("created_at"));
            }

            resultSet.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return user;
    }

    // ----------------------------------------------------
    // Login User
    // ----------------------------------------------------
    @Override
    public User loginUser(String email, String password) {

        String query = "SELECT user_id, full_name, email, phone, password, address, created_at "
                     + "FROM user WHERE email=? AND password=?";

        User user = null;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                user = new User();

                user.setUserId(resultSet.getInt("user_id"));
                user.setFullName(resultSet.getString("full_name"));
                user.setEmail(resultSet.getString("email"));
                user.setPhone(resultSet.getString("phone"));
                user.setPassword(resultSet.getString("password"));
                user.setAddress(resultSet.getString("address"));
                user.setCreatedAt(resultSet.getTimestamp("created_at"));
            }

            resultSet.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return user;
    }
    
 // ----------------------------------------------------
    // Get All Users
    // ----------------------------------------------------
    @Override
    public List<User> getAllUsers() {

        String query = "SELECT user_id, full_name, email, phone, password, address, created_at FROM user";

        List<User> userList = new ArrayList<>();

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                User user = new User();

                user.setUserId(resultSet.getInt("user_id"));
                user.setFullName(resultSet.getString("full_name"));
                user.setEmail(resultSet.getString("email"));
                user.setPhone(resultSet.getString("phone"));
                user.setPassword(resultSet.getString("password"));
                user.setAddress(resultSet.getString("address"));
                user.setCreatedAt(resultSet.getTimestamp("created_at"));

                userList.add(user);
            }

            resultSet.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return userList;
    }

    // ----------------------------------------------------
    // Update User
    // ----------------------------------------------------
    @Override
    public int updateUser(User user) {

        String query = "UPDATE user SET full_name=?, email=?, phone=?, password=?, address=? WHERE user_id=?";

        int result = 0;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setString(1, user.getFullName());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setString(3, user.getPhone());
            preparedStatement.setString(4, user.getPassword());
            preparedStatement.setString(5, user.getAddress());
            preparedStatement.setInt(6, user.getUserId());

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;
    }

    // ----------------------------------------------------
    // Delete User
    // ----------------------------------------------------
    @Override
    public int deleteUser(int userId) {

        String query = "DELETE FROM user WHERE user_id=?";

        int result = 0;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, userId);

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;
    }

}