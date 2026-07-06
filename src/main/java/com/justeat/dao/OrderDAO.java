package com.justeat.dao;

import java.util.List;

import com.justeat.model.Order;

/*
 * ==========================================================
 * Interface Name : OrderDAO
 * Purpose        : Declares all database operations
 *                  related to Orders
 * ==========================================================
 */

public interface OrderDAO {

    /*
     * ==========================================================
     * Add New Order
     * Returns generated Order ID
     * ==========================================================
     */
    int addOrder(Order order);

    /*
     * ==========================================================
     * Get Order By Order ID
     * ==========================================================
     */
    Order getOrderById(int orderId);

    /*
     * ==========================================================
     * Get All Orders of a User
     * ==========================================================
     */
    List<Order> getOrdersByUserId(int userId);

    /*
     * ==========================================================
     * Update Order Status
     * ==========================================================
     */
    int updateOrderStatus(int orderId, String orderStatus);

    /*
     * ==========================================================
     * Delete Order
     * ==========================================================
     */
    int deleteOrder(int orderId);

}