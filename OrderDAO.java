
package com.agromarket.dao;

import com.agromarket.entity.Order;
import com.agromarket.util.DatabaseContext;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    // Add a new order
    public boolean addOrder(Order order) throws SQLException {

        String sql = "INSERT INTO `order` " +
                "(OrderID, BuyerID, OrderDate, Status, TotalAmount) " +
                "VALUES (?, ?, ?, ?, ?)";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, order.getOrderId());
            ps.setInt(2, order.getBuyerId());
            ps.setDate(3, Date.valueOf(order.getOrderDate()));
            ps.setString(4, order.getStatus());
            ps.setDouble(5, order.getTotalAmount());

            return ps.executeUpdate() > 0;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Find order by ID
    public Order getOrderById(int orderId) throws SQLException {

        String sql = "SELECT * FROM `order` WHERE OrderID = ?";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Order(
                            rs.getInt("OrderID"),
                            rs.getInt("BuyerID"),
                            rs.getDate("OrderDate").toLocalDate(),
                            rs.getString("Status"),
                            rs.getDouble("TotalAmount")
                    );
                }
            }

            return null;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Get all orders
    public List<Order> getAllOrders() throws SQLException {

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM `order`";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Order order = new Order(
                        rs.getInt("OrderID"),
                        rs.getInt("BuyerID"),
                        rs.getDate("OrderDate").toLocalDate(),
                        rs.getString("Status"),
                        rs.getDouble("TotalAmount")
                );

                orders.add(order);
            }

            return orders;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Update order status
    public boolean updateOrderStatus(int orderId, String status)
            throws SQLException {

        String sql = "UPDATE `order` SET Status = ? WHERE OrderID = ?";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Delete an order
    public boolean deleteOrder(int orderId) throws SQLException {

        String sql = "DELETE FROM `order` WHERE OrderID = ?";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            return ps.executeUpdate() > 0;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }
}
