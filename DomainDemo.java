
package com.agromarket;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.agromarket.entity.Discountable;
import com.agromarket.entity.Perishable;
import com.agromarket.entity.NonPerishable;

public class DomainDemo {

    public static void main(String[] args) {

        List<Discountable> products = new ArrayList<>();

        Perishable tomato = new Perishable(
                1, 101, "Tomato", 50, 40,
                LocalDate.now().minusDays(5),
                LocalDate.now().plusDays(2)
        );

        tomato.setShelfLifeDays(7);
        products.add(tomato);

        NonPerishable rice = new NonPerishable(
                2, 101, "Rice", 100, 60,
                LocalDate.now().minusDays(10),
                LocalDate.now().plusYears(1)
        );

        products.add(rice);

        for (Discountable product : products) {
            System.out.println(
                    "Price after discount: "
                    + product.applyDiscountIfNearExpiry()
            );
        }
    }
}

