
package com.agromarket;

import com.agromarket.entity.Order;
import com.agromarket.entity.OrderItem;
import com.agromarket.exception.EmptyOrderException;
import com.agromarket.exception.InsufficientProduceException;

import java.time.LocalDate;

public class OrderTest {

    public static void main(String[] args) {

        Order order = new Order(
                501, 101, LocalDate.now(), "Placed", 0
        );

        OrderItem item1 = new OrderItem(1, 501, 1, 10, 40);
        OrderItem item2 = new OrderItem(2, 501, 2, 5, 60);

        order.addItem(item1);
        order.addItem(item2);

        System.out.println("Total amount: " + order.calculateTotal());

        try {
            order.confirm();
        } catch (EmptyOrderException | InsufficientProduceException e) {
            System.out.println("Order error: " + e.getMessage());
        }

        System.out.println("Order status: " + order.getStatus());

        Order emptyOrder = new Order();

        try {
            emptyOrder.confirm();
        } catch (EmptyOrderException | InsufficientProduceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
