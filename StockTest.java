package com.agromarket;

import java.time.LocalDate;
import com.agromarket.entity.Perishable;

public class StockTest {

    public static void main(String[] args) {

        Perishable tomato = new Perishable(
                1, 101, "Tomato", 50, 40,
                LocalDate.now(),
                LocalDate.now().plusDays(5)
        );

        System.out.println("Original stock: "
                + tomato.getQuantityKg() + " kg");

        tomato.reduceStock(10);

        System.out.println("Stock after reduction: "
                + tomato.getQuantityKg() + " kg");

        try {
            tomato.reduceStock(100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Final stock: "
                + tomato.getQuantityKg() + " kg");
    }
}