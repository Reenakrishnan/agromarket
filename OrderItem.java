
package com.agromarket.entity;

public class OrderItem {

    private int orderItemId;
    private int orderId;
    private int produceId;
    private double quantityKg;
    private double pricePerKg;

    // Actual Produce object for stock management
    private Produce produce;

    public OrderItem() {
    }

    // Constructor used by the DAO
    public OrderItem(int orderItemId, int orderId,
                     int produceId, double quantityKg,
                     double pricePerKg) {

        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.produceId = produceId;
        setQuantityKg(quantityKg);
        setPricePerKg(pricePerKg);
    }

    // Constructor used when creating an order with a Produce object
    public OrderItem(int orderItemId, int orderId,
                     Produce produce, double quantityKg) {

        if (produce == null) {
            throw new IllegalArgumentException(
                    "Produce cannot be null");
        }

        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.produce = produce;
        this.produceId = produce.getProduceId();
        this.pricePerKg = produce.getPricePerKg();
        setQuantityKg(quantityKg);
    }

    public int getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getProduceId() {
        return produceId;
    }

    public void setProduceId(int produceId) {
        this.produceId = produceId;
    }

    public Produce getProduce() {
        return produce;
    }

    public void setProduce(Produce produce) {
        if (produce == null) {
            throw new IllegalArgumentException(
                    "Produce cannot be null");
        }

        this.produce = produce;
        this.produceId = produce.getProduceId();
        this.pricePerKg = produce.getPricePerKg();
    }

    public double getQuantityKg() {
        return quantityKg;
    }

    public void setQuantityKg(double quantityKg) {
        if (quantityKg <= 0) {
            throw new IllegalArgumentException(
                    "Order quantity must be greater than zero");
        }

        this.quantityKg = quantityKg;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public void setPricePerKg(double pricePerKg) {
        if (pricePerKg < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative");
        }

        this.pricePerKg = pricePerKg;
    }

    public void validateStock(Produce produce) {
        if (produce == null) {
            throw new IllegalArgumentException(
                    "Produce cannot be null");
        }

        if (quantityKg > produce.getQuantityKg()) {
            throw new IllegalArgumentException(
                    "Ordered quantity exceeds available stock");
        }
    }

    public double subtotal() {
        return quantityKg * pricePerKg;
    }
}
