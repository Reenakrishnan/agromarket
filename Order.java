
package com.agromarket.entity;

import com.agromarket.exception.EmptyOrderException;
import com.agromarket.exception.InsufficientProduceException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private int orderId;
    private int buyerId;
    private LocalDate orderDate;
    private String status;
    private double totalAmount;

    private List<OrderItem> items = new ArrayList<>();

    public Order() {
    }

    public Order(int orderId, int buyerId, LocalDate orderDate,String status, double totalAmount) {
        this.orderId = orderId;
        this.buyerId = buyerId;
        this.orderDate = orderDate;
        this.status = status;
        this.totalAmount = totalAmount;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(int buyerId) {
        this.buyerId = buyerId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void addItem(OrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException(
                    "Order item cannot be null");
        }

        items.add(item);
    }

    public double calculateTotal() {
        totalAmount = 0;

        for (OrderItem item : items) {
            totalAmount += item.subtotal();
        }

        return totalAmount;
    }

    public void confirm()
            throws EmptyOrderException, InsufficientProduceException {

        if (items.isEmpty()) {
            throw new EmptyOrderException(
                    "Cannot confirm an empty order");
        }

        // Validate every item before changing any stock.
        for (OrderItem item : items) {

            Produce produce = item.getProduce();

            if (produce == null) {
                throw new InsufficientProduceException(
                        "Produce object is missing for an order item");
            }

            try {
                item.validateStock(produce);
            } catch (IllegalArgumentException e) {
                throw new InsufficientProduceException(e.getMessage());
            }
        }

        // Reduce stock only after all validations pass.
        for (OrderItem item : items) {
            item.getProduce().reduceStock(item.getQuantityKg());
        }

        calculateTotal();
        status = "Confirmed";
    }
}
