package com.justeat.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.justeat.DBUtil.DBConnection;
import com.justeat.dao.OrderItemDAO;
import com.justeat.model.OrderItem;

/*
 * ==========================================================
 * Class Name : OrderItemDAOImpl
 * Purpose    : Implements all methods declared in OrderItemDAO
 * ==========================================================
 */

public class OrderItemDAOImpl implements OrderItemDAO {

    // ----------------------------------------------------
    // Add Order Item
    // ----------------------------------------------------
    @Override
    public int addOrderItem(OrderItem orderItem) {

        String query =
        "INSERT INTO order_item(order_id,menu_id,quantity,price,total_price) VALUES(?,?,?,?,?)";

        int result = 0;

        try (

                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);

        ) {

            preparedStatement.setInt(1, orderItem.getOrderId());

            preparedStatement.setInt(2, orderItem.getMenuId());

            preparedStatement.setInt(3, orderItem.getQuantity());

            preparedStatement.setDouble(4, orderItem.getPrice());

            preparedStatement.setDouble(5, orderItem.getTotalPrice());

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;

    }
    // ----------------------------------------------------
    // Get Order Items By Order ID
    // ----------------------------------------------------
    @Override
    public List<OrderItem> getOrderItemsByOrderId(int orderId) {

        String query = "SELECT * FROM order_item WHERE order_id=?";

        List<OrderItem> orderItemList = new ArrayList<>();

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, orderId);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                OrderItem orderItem = new OrderItem();

                orderItem.setOrderItemId(resultSet.getInt("order_item_id"));
                orderItem.setOrderId(resultSet.getInt("order_id"));
                orderItem.setMenuId(resultSet.getInt("menu_id"));
                orderItem.setQuantity(resultSet.getInt("quantity"));
                orderItem.setPrice(resultSet.getDouble("price"));
                orderItem.setTotalPrice(resultSet.getDouble("total_price"));

                orderItemList.add(orderItem);
            }

            resultSet.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return orderItemList;
    }
    
    // ----------------------------------------------------
    // Update Order Item
    // ----------------------------------------------------
    @Override
    public int updateOrderItem(OrderItem orderItem) {

        String query =
        "UPDATE order_item SET quantity=?, price=?, total_price=? WHERE order_item_id=?";

        int result = 0;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, orderItem.getQuantity());
            preparedStatement.setDouble(2, orderItem.getPrice());
            preparedStatement.setDouble(3, orderItem.getTotalPrice());
            preparedStatement.setInt(4, orderItem.getOrderItemId());

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;
    }
    // ----------------------------------------------------
    // Delete Order Item
    // ----------------------------------------------------
    @Override
    public int deleteOrderItem(int orderItemId) {

        String query =
        "DELETE FROM order_item WHERE order_item_id=?";

        int result = 0;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, orderItemId);

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;
    }

}