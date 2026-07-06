package com.justeat.controller;

import java.io.IOException;

import com.justeat.dao.UserDAO;
import com.justeat.dao.impl.UserDAOImpl;
import com.justeat.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * ==========================================================
 * Class Name : SignupServlet
 * Purpose    : Handles user registration
 * ==========================================================
 */

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // DAO object to perform database operations
    private UserDAO userDAO = new UserDAOImpl();

    /*
     * Handles POST request from signup.jsp
     */
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Read data from signup form
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String address = request.getParameter("address");

        // Create User object
        User user = new User();

        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        user.setPassword(password);
        user.setAddress(address);

        // Save user in database
        int result = userDAO.addUser(user);

        if (result > 0) {

            // Registration successful
            response.sendRedirect("login.jsp");

        } else {

            // Registration failed
            response.getWriter().println("<h2>Registration Failed!</h2>");

        }

    }

}