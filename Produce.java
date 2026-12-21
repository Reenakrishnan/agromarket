
package com.agromarket.entity;

import java.time.LocalDate;

public abstract class Produce {

    private int produceId;
    private int farmId;
    private String cropName;
    private double quantityKg;
    private double pricePerKg;
    private LocalDate harvestDate;
    private LocalDate bestBeforeDate;

    public Produce() {
    }

    public Produce(int produceId, int farmId, String cropName,double quantityKg, double pricePerKg,LocalDate harvestDate, LocalDate bestBeforeDate) {

        this.produceId = produceId;
        this.farmId = farmId;
        this.cropName = cropName;
        setQuantityKg(quantityKg);
        setPricePerKg(pricePerKg);
        this.harvestDate = harvestDate;
        this.bestBeforeDate = bestBeforeDate;
    }

    public boolean isNearExpiry(int days) {

        if (days < 0) {
            throw new IllegalArgumentException(
                    "Days cannot be negative");
        }

        if (bestBeforeDate == null) {
            return false;
        }

        LocalDate today = LocalDate.now();

        return !bestBeforeDate.isBefore(today)
                && !bestBeforeDate.isAfter(today.plusDays(days));
    }

    public int getProduceId() {
        return produceId;
    }

    public void setProduceId(int produceId) {
        this.produceId = produceId;
    }

    public int getFarmId() {
        return farmId;
    }

    public void setFarmId(int farmId) {
        this.farmId = farmId;
    }

    public String getCropName() {
        return cropName;
    }

    public void setCropName(String cropName) {
        this.cropName = cropName;
    }

    public double getQuantityKg() {
        return quantityKg;
    }

    public void setQuantityKg(double quantityKg) {
        if (quantityKg < 0) {
            throw new IllegalArgumentException(
                    "Quantity cannot be negative");
        }
        this.quantityKg = quantityKg;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public double getPricePerKG() {
        return pricePerKg;
    }

    public void setPricePerKg(double pricePerKg) {
        if (pricePerKg < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative");
        }
        this.pricePerKg = pricePerKg;
    }

    public LocalDate getHarvestDate() {
        return harvestDate;
    }

    public void setHarvestDate(LocalDate harvestDate) {
        this.harvestDate = harvestDate;
    }

    public LocalDate getBestBeforeDate() {
        return bestBeforeDate;
    }

    public void setBestBeforeDate(LocalDate bestBeforeDate) {
        this.bestBeforeDate = bestBeforeDate;
    }

    public void reduceStock(double kg) {

        if (kg <= 0 || kg > quantityKg) {
            throw new IllegalArgumentException(
                    "Invalid stock reduction quantity");
        }

        quantityKg -= kg;
    }
}
