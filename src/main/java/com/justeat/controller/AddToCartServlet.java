package com.justeat.controller;

import java.io.IOException;

import com.justeat.dao.MenuDAO;
import com.justeat.dao.impl.MenuDAOImpl;
import com.justeat.model.Cart;
import com.justeat.model.Menu;
import com.justeat.model.OrderItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addToCart")
public class AddToCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MenuDAO menuDAO;

    @Override
    public void init() throws ServletException {
        menuDAO = new MenuDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String menuIdStr = request.getParameter("menuId");
        String quantityStr = request.getParameter("quantity");
        String restaurantIdStr = request.getParameter("restaurantId");

        System.out.println("menuId = " + menuIdStr);
        System.out.println("quantity = " + quantityStr);
        System.out.println("restaurantId = " + restaurantIdStr);

        // ✅ VALIDATION FIX
        if (menuIdStr == null || menuIdStr.trim().isEmpty() ||
            quantityStr == null || quantityStr.trim().isEmpty() ||
            restaurantIdStr == null || restaurantIdStr.trim().isEmpty()) {

            response.setContentType("text/html");
            response.getWriter().println("<h2>Invalid request: Missing parameters</h2>");
            return;
        }

        int menuId;
        int quantity;
        int restaurantId;

        // ✅ SAFE PARSING FIX
        try {
            menuId = Integer.parseInt(menuIdStr.trim());
            quantity = Integer.parseInt(quantityStr.trim());
            restaurantId = Integer.parseInt(restaurantIdStr.trim());
        } catch (NumberFormatException e) {
            response.getWriter().println("<h2>Invalid number format in request</h2>");
            return;
        }

        Menu menu = menuDAO.getMenuById(menuId);

        if (menu == null) {
            response.getWriter().println("Menu Item Not Found");
            return;
        }

        HttpSession session = request.getSession();

        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null) {
            cart = new Cart();
        }

        OrderItem item = new OrderItem();

        item.setMenuId(menu.getMenuId());
        item.setItemName(menu.getItemName());
        item.setPrice(menu.getPrice());
        item.setQuantity(quantity);
        item.setTotalPrice(menu.getPrice() * quantity);
        item.setImageUrl(menu.getImageUrl());

        cart.addItem(item);

        session.setAttribute("cart", cart);

        // ✅ NEW: SUCCESS MESSAGE ADDED
        session.setAttribute("successMessage",
                "🛒 " + menu.getItemName() + " added to cart successfully!");

        response.sendRedirect(request.getContextPath()
                + "/menu?restaurantId=" + restaurantId);
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }
}