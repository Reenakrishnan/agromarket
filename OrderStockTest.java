
package com.agromarket;

import java.time.LocalDate;

import com.agromarket.entity.Order;
import com.agromarket.entity.OrderItem;
import com.agromarket.service.OrderService;
import com.agromarket.service.impl.OrderServiceImpl;

public class OrderStockTest {

    public static void main(String[] args) {

        try {
            OrderService orderService = new OrderServiceImpl();

            // Create a new order
            Order order = new Order(
                    1002,
                    1,
                    LocalDate.now(),
                    "Placed",
                    0
            );

            // Request more stock than available
            OrderItem rice = new OrderItem(
                    13, 1002, 1, 999999, 40
            );

            order.addItem(rice);

            System.out.println("Order total before placement: "
                    + order.calculateTotal());

            // Test order placement and rollback
            boolean placed = orderService.placeOrder(order);

            if (placed) {
                System.out.println("Order placed successfully!");
                System.out.println("Order ID: " + order.getOrderId());
                System.out.println("Order total: " + order.getTotalAmount());
                System.out.println("Order status: " + order.getStatus());
            } else {
                System.out.println("Order placement failed.");
            }

        } catch (Exception e) {
            System.out.println("Order error: " + e.getMessage());
        }
    }
}
