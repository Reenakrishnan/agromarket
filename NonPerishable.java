
package com.agromarket.entity;

import java.time.LocalDate;

public class NonPerishable extends Produce implements Discountable {

    // Default constructor
    public NonPerishable() {
        super();
    }

    // Parameterized constructor
    public NonPerishable(int produceId, int farmId, String cropName,
                         double quantityKG, double pricePerKG,
                         LocalDate harvestDate, LocalDate bestBeforeDate) {

        super(produceId, farmId, cropName, quantityKG,
              pricePerKG, harvestDate, bestBeforeDate);
    }

    // Non-perishable products do not need an expiry discount
    @Override
    public double applyDiscountIfNearExpiry() {
        return getPricePerKG();
    }
}



