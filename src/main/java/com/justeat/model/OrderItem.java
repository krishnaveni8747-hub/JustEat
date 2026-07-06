package com.justeat.model;

/*
 * ==========================================================
 * Class Name : OrderItem
 * Purpose    : Stores Order Item table data
 * ==========================================================
 */

public class OrderItem {

    // Primary Key
    private int orderItemId;

    // Order ID (Foreign Key)
    private int orderId;

    // Menu ID (Foreign Key)
    private int menuId;

    // Food Name (For Cart Display)
    private String itemName;

    // Food Image (For Cart Display)
    private String imageUrl;

    // Quantity Ordered
    private int quantity;

    // Price of One Item
    private double price;

    // Total Price (Price × Quantity)
    private double totalPrice;

    /*
     * ==========================================================
     * Default Constructor
     * ==========================================================
     */

    public OrderItem() {

    }

    /*
     * ==========================================================
     * Parameterized Constructor
     * ==========================================================
     */

    public OrderItem(int orderItemId,
                     int orderId,
                     int menuId,
                     String itemName,
                     String imageUrl,
                     int quantity,
                     double price,
                     double totalPrice) {

        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.menuId = menuId;
        this.itemName = itemName;
        this.imageUrl = imageUrl;
        this.quantity = quantity;
        this.price = price;
        this.totalPrice = totalPrice;
    }

    /*
     * ==========================================================
     * Getters and Setters
     * ==========================================================
     */

    public int getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

}