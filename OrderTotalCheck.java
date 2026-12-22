
package com.agromarket;

import java.time.LocalDate;
import com.agromarket.entity.Order;
import com.agromarket.entity.OrderItem;

public class OrderTotalCheck {

    public static void main(String[] args) {

        Order order = new Order(
                1003, 1, LocalDate.now(), "Placed", 0
        );

        OrderItem rice = new OrderItem(20, 1003, 1, 10, 45);
        OrderItem tomato = new OrderItem(21, 1003, 2, 20, 30);

        order.addItem(rice);
        order.addItem(tomato);

        System.out.println("Calculated Order Total: "
                + order.calculateTotal());
    }
}
