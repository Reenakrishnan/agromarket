package com.agromarket;

import com.agromarket.entity.DeliveryRoute;

public class DeliveryRouteTest {

    public static void main(String[] args) {

        DeliveryRoute route = new DeliveryRoute(
                1, 101, 201, 120, 0
        );

        System.out.println("Distance: "
                + route.getDistanceKm() + " km");

        System.out.println("Estimated delivery time: "
                + route.estimateDeliveryWindow() + " hours");
    }
}