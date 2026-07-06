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
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {

        userDAO = new UserDAOImpl();

    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Get login details
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Validate user
        User user = userDAO.loginUser(email, password);

        if (user != null) {

            // Create Session
            HttpSession session = request.getSession();

            session.setAttribute("loggedInUser", user);

            // Redirect to HomeServlet
            response.sendRedirect(request.getContextPath() + "/home");

        } else {

            request.setAttribute("errorMessage", "Invalid Email or Password");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);

        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);

    }
}