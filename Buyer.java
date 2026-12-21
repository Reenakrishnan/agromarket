
package com.agromarket.entity;

import java.util.ArrayList;
import java.util.List;

public class Buyer {

    private int buyerId;
    private String businessName;
    private String contactEmail;
    private String city;

    private List<Order> orderHistory = new ArrayList<>();

    public Buyer() {
    }

    public Buyer(int buyerId, String businessName,
                 String contactEmail, String city) {
        this.buyerId = buyerId;
        this.businessName = businessName;
        setContactEmail(contactEmail);
        this.city = city;
    }

    public int getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(int buyerId) {
        this.buyerId = buyerId;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        if (contactEmail == null ||
                contactEmail.indexOf('@') <= 0 ||
                contactEmail.indexOf('@') != contactEmail.lastIndexOf('@') ||
                contactEmail.endsWith("@")) {
            throw new IllegalArgumentException(
                    "Email must contain exactly one @");
        }

        this.contactEmail = contactEmail;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<Order> getOrderHistory() {
        return orderHistory;
    }

    public void placeOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException(
                    "Order cannot be null");
        }

        orderHistory.add(order);
    }
}
