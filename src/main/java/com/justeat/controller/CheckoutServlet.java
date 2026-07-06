package com.justeat.controller;

import java.io.IOException;

import com.justeat.dao.OrderDAO;
import com.justeat.dao.OrderItemDAO;
import com.justeat.dao.impl.OrderDAOImpl;
import com.justeat.dao.impl.OrderItemDAOImpl;
import com.justeat.model.Cart;
import com.justeat.model.Order;
import com.justeat.model.OrderItem;
import com.justeat.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/*
 * ==========================================================
 * Servlet Name : CheckoutServlet
 * URL Mapping  : /checkout
 * Purpose      : Place Order
 * ==========================================================
 */

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private OrderDAO orderDAO;
    private OrderItemDAO orderItemDAO;

    @Override
    public void init() throws ServletException {

        orderDAO = new OrderDAOImpl();
        orderItemDAO = new OrderItemDAOImpl();

    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("checkout.jsp")
               .forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("loggedInUser");

        Cart cart = (Cart) session.getAttribute("cart");

        if (user == null || cart == null || cart.getItems().isEmpty()) {

            response.sendRedirect("home");
            return;

        }

        // ===========================
        // Create Order
        // ===========================

        Order order = new Order();

        order.setUserId(user.getUserId());

        order.setTotalAmount(cart.getTotalAmount());

        order.setOrderStatus("Pending");

        // Save Order
        int orderId = orderDAO.addOrder(order);

        // ===========================
        // Save Order Items
        // ===========================

        for (OrderItem item : cart.getItems()) {

            item.setOrderId(orderId);

            orderItemDAO.addOrderItem(item);

        }

        // ===========================
        // Clear Cart
        // ===========================

        cart.clearCart();

        session.setAttribute("cart", cart);

        // ===========================
        // Success Message
        // ===========================

        session.setAttribute(
                "orderMessage",
                "🎉 Your order has been placed successfully!");

        response.sendRedirect("orderSuccess.jsp");

    }

}