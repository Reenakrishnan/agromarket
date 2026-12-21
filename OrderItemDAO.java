
package com.agromarket.dao;

import com.agromarket.entity.OrderItem;
import com.agromarket.util.DatabaseContext;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderItemDAO {

    // Add an item to an order
    public boolean addOrderItem(OrderItem item) throws SQLException {

        String sql = "INSERT INTO orderitem " +
                "(OrderItemID, OrderID, ProduceID, QuantityKG, PricePerKg) " +
                "VALUES (?, ?, ?, ?, ?)";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, item.getOrderItemId());
            ps.setInt(2, item.getOrderId());
            ps.setInt(3, item.getProduceId());
            ps.setDouble(4, item.getQuantityKg());
            ps.setDouble(5, item.getPricePerKg());

            return ps.executeUpdate() > 0;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Get items belonging to an order
    public List<OrderItem> getItemsByOrderId(int orderId)
            throws SQLException {

        List<OrderItem> items = new ArrayList<>();

        String sql = "SELECT OrderItemID, OrderID, ProduceID, " +
                "QuantityKG, PricePerKg " +
                "FROM orderitem WHERE OrderID = ?";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    OrderItem item = new OrderItem(
                            rs.getInt("OrderItemID"),
                            rs.getInt("OrderID"),
                            rs.getInt("ProduceID"),
                            rs.getDouble("QuantityKG"),
                            rs.getDouble("PricePerKg")
                    );

                    items.add(item);
                }
            }

            return items;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Update item quantity
    public boolean updateQuantity(int itemId, double quantityKg)
            throws SQLException {

        if (quantityKg <= 0) {
            throw new IllegalArgumentException(
                    "Order quantity must be greater than zero");
        }

        String sql = "UPDATE orderitem SET QuantityKG = ? " +
                "WHERE OrderItemID = ?";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, quantityKg);
            ps.setInt(2, itemId);

            return ps.executeUpdate() > 0;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Delete an order item
    public boolean deleteOrderItem(int itemId) throws SQLException {

        String sql = "DELETE FROM orderitem WHERE OrderItemID = ?";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, itemId);

            return ps.executeUpdate() > 0;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }
}
