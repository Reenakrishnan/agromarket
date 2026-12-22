package com.agromarket.service;

import com.agromarket.entity.OrderItem;
import java.sql.SQLException;
import java.util.List;

public interface OrderItemService {

    boolean addOrderItem(OrderItem item) throws SQLException;

    List<OrderItem> getItemsByOrderId(int orderId)
            throws SQLException;

    boolean updateQuantity(int itemId, double quantityKg)
            throws SQLException;

    boolean deleteOrderItem(int itemId) throws SQLException;
}