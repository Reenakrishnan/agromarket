
package com.agromarket.service;

import com.agromarket.entity.Order;
import com.agromarket.exception.EmptyOrderException;
import com.agromarket.exception.InsufficientProduceException;

import java.sql.SQLException;
import java.util.List;

public interface OrderService {

    boolean addOrder(Order order) throws SQLException;

    // Place an order with items and stock reservation
    boolean placeOrder(Order order)
            throws SQLException, EmptyOrderException,
                   InsufficientProduceException;

    Order getOrderById(int orderId) throws SQLException;

    List<Order> getAllOrders() throws SQLException;

    boolean updateOrderStatus(int orderId, String status)
            throws SQLException;

    boolean deleteOrder(int orderId) throws SQLException;
}
