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
 * Servlet Name : HomeServlet
 * URL Mapping  : /home
 * Purpose      : Displays all restaurants and supports search
 * ==========================================================
 */

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private RestaurantDAO restaurantDAO;

    @Override
    public void init() throws ServletException {

        restaurantDAO = new RestaurantDAOImpl();

    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Search keyword from search box
        String keyword = request.getParameter("keyword");

        List<Restaurant> restaurantList;

        // If search box is empty
        if (keyword == null || keyword.trim().isEmpty()) {

            restaurantList = restaurantDAO.getAllRestaurants();

        } 
        // Search restaurant
        else {

            restaurantList = restaurantDAO.searchRestaurant(keyword.trim());

        }

        // Send data to JSP
        request.setAttribute("restaurantList", restaurantList);

        // Open Home Page
        RequestDispatcher dispatcher =
                request.getRequestDispatcher("home.jsp");

        dispatcher.forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);

    }

}