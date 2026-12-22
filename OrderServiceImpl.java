
package com.agromarket.service.impl;

import com.agromarket.entity.Order;
import com.agromarket.entity.OrderItem;
import com.agromarket.entity.Produce;

import com.agromarket.dao.OrderDAO;
import com.agromarket.dao.OrderItemDAO;
import com.agromarket.dao.ProduceDAO;

import com.agromarket.service.OrderService;
import com.agromarket.util.DatabaseContext;

import java.sql.SQLException;
import java.util.List;

public class OrderServiceImpl implements OrderService {

    private OrderDAO orderDAO = new OrderDAO();
    private OrderItemDAO orderItemDAO = new OrderItemDAO();
    private ProduceDAO produceDAO = new ProduceDAO();

    // Add a new order
    @Override
    public boolean addOrder(Order order) throws SQLException {

        DatabaseContext.beginTransaction();

        try {
            boolean added = orderDAO.addOrder(order);

            if (added) {
                DatabaseContext.commit();
            } else {
                DatabaseContext.rollback();
            }

            return added;

        } catch (SQLException | RuntimeException e) {
            DatabaseContext.rollback();
            throw e;

        } finally {
            DatabaseContext.closeTransaction();
        }
    }

    // Place complete order with items and stock reservation
    @Override
    public boolean placeOrder(Order order) throws SQLException {

        if (order == null) {
            throw new SQLException("Order cannot be null.");
        }

        List<OrderItem> items = order.getItems();

        if (items == null || items.isEmpty()) {
            throw new SQLException("Cannot place an empty order.");
        }

        DatabaseContext.beginTransaction();

        try {

            // Step 1: Validate items and capture purchase prices
            for (OrderItem item : items) {

                if (item == null) {
                    throw new SQLException(
                            "Order contains an invalid item.");
                }

                if (item.getQuantityKg() <= 0) {
                    throw new SQLException(
                            "Order quantity must be greater than zero.");
                }

                Produce produce =
                        produceDAO.getProduceById(item.getProduceId());

                if (produce == null) {
                    throw new SQLException(
                            "Produce not found. Produce ID: "
                                    + item.getProduceId());
                }

                // Save the price at the time of purchase
                item.setPricePerKg(produce.getPricePerKg());

                // Connect item with this order
                item.setOrderId(order.getOrderId());
            }

            // Step 2: Calculate total using captured prices
            order.calculateTotal();

            // Step 3: Set initial status
            order.setStatus("Placed");

            // Step 4: Insert the order
            boolean orderAdded = orderDAO.addOrder(order);

            if (!orderAdded) {
                throw new SQLException("Failed to add order.");
            }

            // Step 5: Reserve stock and insert order items
            for (OrderItem item : items) {

                boolean stockReserved = produceDAO.reserveStock(
                        item.getProduceId(),
                        item.getQuantityKg()
                );

                if (!stockReserved) {
                    throw new SQLException(
                            "Insufficient stock or produce not found. "
                                    + "Produce ID: "
                                    + item.getProduceId());
                }

                boolean itemAdded =
                        orderItemDAO.addOrderItem(item);

                if (!itemAdded) {
                    throw new SQLException(
                            "Failed to add order item.");
                }
            }

            // Step 6: Confirm the order
            boolean statusUpdated = orderDAO.updateOrderStatus(
                    order.getOrderId(),
                    "Confirmed"
            );

            if (!statusUpdated) {
                throw new SQLException(
                        "Failed to confirm order.");
            }

            // Step 7: Commit all changes
            DatabaseContext.commit();

            order.setStatus("Confirmed");

            return true;

        } catch (SQLException | RuntimeException e) {

            // Roll back all database changes if anything fails
            DatabaseContext.rollback();
            throw e;

        } finally {
            DatabaseContext.closeTransaction();
        }
    }

    // Find order by ID
    @Override
    public Order getOrderById(int orderId) throws SQLException {
        return orderDAO.getOrderById(orderId);
    }

    // Get all orders
    @Override
    public List<Order> getAllOrders() throws SQLException {
        return orderDAO.getAllOrders();
    }

    // Update order status
    @Override
    public boolean updateOrderStatus(int orderId, String status)
            throws SQLException {
        return orderDAO.updateOrderStatus(orderId, status);
    }

    // Delete an order
    @Override
    public boolean deleteOrder(int orderId) throws SQLException {
        return orderDAO.deleteOrder(orderId);
    }
}
