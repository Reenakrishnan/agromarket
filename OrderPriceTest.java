
package com.agromarket;

import java.time.LocalDate;

import com.agromarket.entity.Order;
import com.agromarket.entity.OrderItem;
import com.agromarket.service.OrderService;
import com.agromarket.service.impl.OrderServiceImpl;

public class OrderPriceTest {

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

            // Add Rice - 10 kg
            OrderItem rice = new OrderItem(
                    13, 1002, 1, 10, 0
            );

            // Add Tomato - 20 kg
            OrderItem tomato = new OrderItem(
                    14, 1002, 2, 20, 0
            );

            order.addItem(rice);
            order.addItem(tomato);

            // Place order
            boolean placed = orderService.placeOrder(order);

            if (placed) {

                System.out.println("Order placed successfully!");
                System.out.println("Order ID: " + order.getOrderId());
                System.out.println("Order total: "
                        + order.getTotalAmount());
                System.out.println("Order status: "
                        + order.getStatus());

                System.out.println("\nOrder Item Details:");

                for (OrderItem item : order.getItems()) {
                    System.out.println(
                            "Produce ID: " + item.getProduceId()
                            + ", Quantity: " + item.getQuantityKg()
                            + ", Purchase Price: " + item.getPricePerKg()
                    );
                }

            } else {
                System.out.println("Order placement failed.");
            }

        } catch (Exception e) {
            System.out.println("Order error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
