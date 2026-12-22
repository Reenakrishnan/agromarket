
package com.agromarket;

import com.agromarket.entity.Buyer;
import com.agromarket.entity.Order;

public class BuyerTest {

    public static void main(String[] args) {

        Buyer buyer = new Buyer(
                101, "ABC Traders", "abc@gmail.com", "Chennai"
        );

        System.out.println("Buyer name: " + buyer.getBusinessName());
        System.out.println("Email: " + buyer.getContactEmail());

        Order order = new Order();

        buyer.placeOrder(order);

        System.out.println("Order history size: "
                + buyer.getOrderHistory().size());

        try {
            buyer.setContactEmail("abc@@gmail.com");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
