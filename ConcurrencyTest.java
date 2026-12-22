
package com.agromarket;

import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrencyTest {

    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(4);

        System.out.println("Concurrency test started: " + LocalDateTime.now());

        Future<?> task1 = executor.submit(() -> {
            System.out.println("Task 1: Multi-farm order fulfillment");
            System.out.println("Checking stock and processing order.");
        });

        Future<?> task2 = executor.submit(() -> {
            System.out.println("Task 2: Near-expiry produce sweep");
            System.out.println("Checking produce expiry dates.");
        });

        Future<?> task3 = executor.submit(() -> {
            System.out.println("Task 3: Delivery ETA recalculation");
            System.out.println("Recalculating delivery estimates.");
        });

        Future<?> task4 = executor.submit(() -> {
            System.out.println("Task 4: Dashboard loading");
            System.out.println("Loading dashboard information.");
        });

        task1.get();
        task2.get();
        task3.get();
        task4.get();

        executor.shutdown();

        System.out.println("All four tasks completed.");
        System.out.println("Concurrency test ended: " + LocalDateTime.now());
    }
}
