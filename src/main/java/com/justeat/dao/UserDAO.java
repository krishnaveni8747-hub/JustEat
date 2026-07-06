package com.justeat.dao;

import java.util.List;

import com.justeat.model.User;

/*
 * ==========================================================
 * Interface Name : UserDAO
 * Purpose        : Declares all database operations
 *                  related to User
 * ==========================================================
 */
public interface UserDAO {

    /*
     * ==========================================================
     * Add a new user into the database
     * Returns:
     * 1 -> Success
     * 0 -> Failure
     * ==========================================================
     */
    int addUser(User user);

    /*
     * ==========================================================
     * Fetch a user using User ID
     * ==========================================================
     */
    User getUserById(int userId);

    /*
     * ==========================================================
     * Fetch a user using Email
     * Useful for checking whether an email already exists
     * ==========================================================
     */
    User getUserByEmail(String email);

    /*
     * ==========================================================
     * Fetch all users from the database
     * ==========================================================
     */
    List<User> getAllUsers();

    /*
     * ==========================================================
     * Update user details
     * Returns:
     * 1 -> Success
     * 0 -> Failure
     * ==========================================================
     */
    int updateUser(User user);

    /*
     * ==========================================================
     * Delete user using User ID
     * Returns:
     * 1 -> Success
     * 0 -> Failure
     * ==========================================================
     */
    int deleteUser(int userId);

    /*
     * ==========================================================
     * Validate Login
     * Checks whether the given email and password exist
     * Returns User object if login is successful
     * Returns null if login fails
     * ==========================================================
     */
    User loginUser(String email, String password);

}