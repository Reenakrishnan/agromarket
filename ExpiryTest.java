package com.agromarket;

import java.time.LocalDate;
import com.agromarket.entity.Perishable;

public class ExpiryTest {

    public static void main(String[] args) {

        Perishable tomato = new Perishable(
                1, 101, "Tomato", 50, 100,
                LocalDate.now().minusDays(5),
                LocalDate.now().plusDays(2)
        );

        System.out.println("Near expiry: "
                + tomato.isNearExpiry(3));

        System.out.println("Original price: "
                + tomato.getPricePerKg());

        System.out.println("Discounted price: "
                + tomato.applyDiscountIfNearExpiry());
    }
}