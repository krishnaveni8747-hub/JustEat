package com.justeat.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.justeat.DBUtil.DBConnection;
import com.justeat.dao.OrderDAO;
import com.justeat.model.Order;

/*
 * ==========================================================
 * Class Name : OrderDAOImpl
 * Purpose    : Implements all methods declared in OrderDAO
 * ==========================================================
 */

public class OrderDAOImpl implements OrderDAO {

    // ==========================================================
    // Add New Order
    // ==========================================================
    @Override
    public int addOrder(Order order) {

        String query =
                "INSERT INTO orders(user_id,total_amount,order_status) VALUES(?,?,?)";

        int generatedOrderId = 0;

        try (
                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(
                                query,
                                Statement.RETURN_GENERATED_KEYS);
        ) {

            preparedStatement.setInt(1, order.getUserId());
            preparedStatement.setDouble(2, order.getTotalAmount());
            preparedStatement.setString(3, order.getOrderStatus());

            preparedStatement.executeUpdate();

            try (ResultSet resultSet = preparedStatement.getGeneratedKeys()) {

                if (resultSet.next()) {

                    generatedOrderId = resultSet.getInt(1);

                }

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return generatedOrderId;
    }

    // ==========================================================
    // Get Order By ID
    // ==========================================================
    @Override
    public Order getOrderById(int orderId) {

        String query = "SELECT * FROM orders WHERE order_id=?";

        Order order = null;

        try (
                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, orderId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                if (resultSet.next()) {

                    order = new Order();

                    order.setOrderId(resultSet.getInt("order_id"));
                    order.setUserId(resultSet.getInt("user_id"));
                    order.setTotalAmount(resultSet.getDouble("total_amount"));
                    order.setOrderStatus(resultSet.getString("order_status"));
                    order.setOrderDate(resultSet.getTimestamp("order_date"));

                }

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return order;
    }

    // ==========================================================
    // Get Orders By User ID
    // ==========================================================
    @Override
    public List<Order> getOrdersByUserId(int userId) {

        String query = "SELECT * FROM orders WHERE user_id=?";

        List<Order> orderList = new ArrayList<>();

        try (
                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, userId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                while (resultSet.next()) {

                    Order order = new Order();

                    order.setOrderId(resultSet.getInt("order_id"));
                    order.setUserId(resultSet.getInt("user_id"));
                    order.setTotalAmount(resultSet.getDouble("total_amount"));
                    order.setOrderStatus(resultSet.getString("order_status"));
                    order.setOrderDate(resultSet.getTimestamp("order_date"));

                    orderList.add(order);

                }

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return orderList;
    }

    // ==========================================================
    // Update Order Status
    // ==========================================================
    @Override
    public int updateOrderStatus(int orderId, String orderStatus) {

        String query =
                "UPDATE orders SET order_status=? WHERE order_id=?";

        int result = 0;

        try (
                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);
        ) {

            preparedStatement.setString(1, orderStatus);
            preparedStatement.setInt(2, orderId);

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;
    }

    // ==========================================================
    // Delete Order
    // ==========================================================
    @Override
    public int deleteOrder(int orderId) {

        String query =
                "DELETE FROM orders WHERE order_id=?";

        int result = 0;

        try (
                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, orderId);

            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return result;
    }

}