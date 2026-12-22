
package com.agromarket;

import com.agromarket.entity.OrderItem;
import com.agromarket.entity.Perishable;
import java.time.LocalDate;

public class OrderItemTest {

    public static void main(String[] args) {

        Perishable tomato = new Perishable(
                1, 101, "Tomato", 50, 40,
                LocalDate.now(),
                LocalDate.now().plusDays(5)
        );

        OrderItem item = new OrderItem(
                1, 501, 1, 10, 40
        );

        item.validateStock(tomato);

        System.out.println("Subtotal: " + item.subtotal());

        try {
            item.setQuantityKg(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            item.setQuantityKg(60);
            item.validateStock(tomato);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
