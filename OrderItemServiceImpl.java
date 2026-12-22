
package com.agromarket.service.impl;

import com.agromarket.entity.OrderItem;
import com.agromarket.dao.OrderItemDAO;
import com.agromarket.service.OrderItemService;
import com.agromarket.util.DatabaseContext;

import java.sql.SQLException;
import java.util.List;

public class OrderItemServiceImpl implements OrderItemService {

    private OrderItemDAO orderItemDAO = new OrderItemDAO();

    @Override
    public boolean addOrderItem(OrderItem item) throws SQLException {

        DatabaseContext.beginTransaction();

        try {
            boolean added = orderItemDAO.addOrderItem(item);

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

    @Override
    public List<OrderItem> getItemsByOrderId(int orderId)
            throws SQLException {
        return orderItemDAO.getItemsByOrderId(orderId);
    }

    @Override
    public boolean updateQuantity(int itemId, double quantityKg)
            throws SQLException {
        return orderItemDAO.updateQuantity(itemId, quantityKg);
    }

    @Override
    public boolean deleteOrderItem(int itemId) throws SQLException {
        return orderItemDAO.deleteOrderItem(itemId);
    }
}
