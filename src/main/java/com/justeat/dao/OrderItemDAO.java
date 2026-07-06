package com.justeat.dao;

import java.util.List;

import com.justeat.model.OrderItem;

/*
 * ==========================================================
 * Interface Name : OrderItemDAO
 * Purpose        : Declares all database operations
 *                  related to Order Items
 * ==========================================================
 */

public interface OrderItemDAO {

    /*
     * ==========================================================
     * Add New Order Item
     * Returns:
     * 1 -> Success
     * 0 -> Failure
     * ==========================================================
     */
    int addOrderItem(OrderItem orderItem);

    /*
     * ==========================================================
     * Get All Items of an Order
     * ==========================================================
     */
    List<OrderItem> getOrderItemsByOrderId(int orderId);

    /*
     * ==========================================================
     * Update Order Item Quantity
     * ==========================================================
     */
    int updateOrderItem(OrderItem orderItem);

    /*
     * ==========================================================
     * Delete Order Item
     * ==========================================================
     */
    int deleteOrderItem(int orderItemId);

}