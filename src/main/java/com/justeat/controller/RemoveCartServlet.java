package com.justeat.controller;

import java.io.IOException;

import com.justeat.model.Cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/*
 * ==========================================================
 * Servlet Name : RemoveCartServlet
 * URL Mapping  : /removeCart
 * Purpose      : Remove Selected Item from Cart
 * ==========================================================
 */

@WebServlet("/removeCart")
public class RemoveCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get Menu ID
        int menuId = Integer.parseInt(request.getParameter("menuId"));

        // Get Session
        HttpSession session = request.getSession();

        // Get Cart
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart != null) {

            // Remove Item
            cart.removeItem(menuId);

        }

        // Redirect back to Cart
        response.sendRedirect("cart");

    }

}