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
 * Servlet Name : UpdateCartServlet
 * URL Mapping  : /updateCart
 * Purpose      : Update Quantity of Cart Items
 * ==========================================================
 */

@WebServlet("/updateCart")
public class UpdateCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get Menu ID
        int menuId = Integer.parseInt(request.getParameter("menuId"));

        // Get Updated Quantity
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        // Get Session
        HttpSession session = request.getSession();

        // Get Cart
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart != null) {

            if (quantity > 0) {

                cart.updateItem(menuId, quantity);

            } else {

                cart.removeItem(menuId);

            }

        }

        // Redirect to Cart Page
        response.sendRedirect("cart");

    }

}