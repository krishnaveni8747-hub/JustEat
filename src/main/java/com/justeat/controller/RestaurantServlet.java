package com.justeat.controller;

import java.io.IOException;
import java.util.List;

import com.justeat.dao.RestaurantDAO;
import com.justeat.dao.impl.RestaurantDAOImpl;
import com.justeat.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * ==========================================================
 * Servlet Name : RestaurantServlet
 * URL Mapping  : /restaurants
 * Purpose      : Fetch all restaurants from database
 *                and forward them to home.jsp
 * ==========================================================
 */
@WebServlet("/restaurants")
public class RestaurantServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get all restaurants
        List<Restaurant> restaurantList = restaurantDAO.getAllRestaurants();

        // Store list in request scope
        request.setAttribute("restaurantList", restaurantList);

        // Forward to JSP
        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/home.jsp");

        dispatcher.forward(request, response);
    }
}