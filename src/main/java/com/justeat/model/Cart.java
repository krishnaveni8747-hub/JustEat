package com.justeat.model;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/*
 * ==========================================================
 * Class Name : Cart
 * Purpose    : Stores all selected menu items in the cart
 * ==========================================================
 */

public class Cart {

    /*
     * Key   -> Menu ID
     * Value -> OrderItem
     */
    private Map<Integer, OrderItem> items;

    /*
     * ==========================================================
     * Default Constructor
     * ==========================================================
     */
    public Cart() {

        items = new LinkedHashMap<>();

    }

    /*
     * ==========================================================
     * Get Cart Items
     * ==========================================================
     */
    public Map<Integer, OrderItem> getCartItems() {

        return items;

    }

    /*
     * ==========================================================
     * Set Cart Items
     * ==========================================================
     */
    public void setCartItems(Map<Integer, OrderItem> items) {

        this.items = items;

    }

    /*
     * ==========================================================
     * Add Item into Cart
     * ==========================================================
     */
    public void addItem(OrderItem item) {

        int menuId = item.getMenuId();

        if (items.containsKey(menuId)) {

            OrderItem existingItem = items.get(menuId);

            existingItem.setQuantity(
                    existingItem.getQuantity() + item.getQuantity());

            existingItem.setTotalPrice(
                    existingItem.getQuantity() * existingItem.getPrice());

        } else {

            items.put(menuId, item);

        }

    }

    /*
     * ==========================================================
     * Update Quantity
     * ==========================================================
     */
    public void updateItem(int menuId, int quantity) {

        if (items.containsKey(menuId)) {

            OrderItem item = items.get(menuId);

            item.setQuantity(quantity);

            item.setTotalPrice(quantity * item.getPrice());

        }

    }

    /*
     * ==========================================================
     * Remove Item
     * ==========================================================
     */
    public void removeItem(int menuId) {

        items.remove(menuId);

    }

    /*
     * ==========================================================
     * Get All Items
     * ==========================================================
     */
    public Collection<OrderItem> getItems() {

        return items.values();

    }

    /*
     * ==========================================================
     * Get Total Items
     * ==========================================================
     */
    public int getTotalItems() {

        return items.size();

    }

    /*
     * ==========================================================
     * Get Total Amount
     * ==========================================================
     */
    public double getTotalAmount() {

        double total = 0;

        for (OrderItem item : items.values()) {

            total += item.getTotalPrice();

        }

        return total;

    }

    /*
     * ==========================================================
     * Check Cart Empty
     * ==========================================================
     */
    public boolean isEmpty() {

        return items.isEmpty();

    }

    /*
     * ==========================================================
     * Clear Cart
     * ==========================================================
     */
    public void clearCart() {

        items.clear();

    }

}