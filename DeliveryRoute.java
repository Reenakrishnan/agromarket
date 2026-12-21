
package com.agromarket.entity;

public class DeliveryRoute {

    private int routeId;
    private int farmId;
    private int buyerId;
    private double distanceKm;
    private double estimatedHours;

    public DeliveryRoute() {
    }

    public DeliveryRoute(int routeId, int farmId, int buyerId,
                         double distanceKm, double estimatedHours) {
        this.routeId = routeId;
        this.farmId = farmId;
        this.buyerId = buyerId;
        setDistanceKm(distanceKm);
        setEstimatedHours(estimatedHours);
    }

    public int getRouteId() {
        return routeId;
    }

    public void setRouteId(int routeId) {
        this.routeId = routeId;
    }

    public int getFarmId() {
        return farmId;
    }

    public void setFarmId(int farmId) {
        this.farmId = farmId;
    }

    public int getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(int buyerId) {
        this.buyerId = buyerId;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException(
                    "Distance cannot be negative");
        }
        this.distanceKm = distanceKm;
    }

    public double getEstimatedHours() {
        return estimatedHours;
    }

    public void setEstimatedHours(double estimatedHours) {
        if (estimatedHours < 0) {
            throw new IllegalArgumentException(
                    "Estimated hours cannot be negative");
        }
        this.estimatedHours = estimatedHours;
    }

    public double estimateDeliveryWindow() {
        // Assumption: average delivery speed is 40 km per hour.
        estimatedHours = distanceKm / 40.0;
        return estimatedHours;
    }
}
