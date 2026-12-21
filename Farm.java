
package com.agromarket.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class Farm {

    private int farmId;
    private String farmName;
    private String region;
    private String ownerName;

    private List<Produce> listedProduce = new ArrayList<>();

    public Farm() {
    }

    public Farm(int farmId, String farmName,
                String region, String ownerName) {
        this.farmId = farmId;
        this.farmName = farmName;
        this.region = region;
        this.ownerName = ownerName;
    }

    public int getFarmId() {
        return farmId;
    }

    public void setFarmId(int farmId) {
        this.farmId = farmId;
    }

    public String getFarmName() {
        return farmName;
    }

    public void setFarmName(String farmName) {
        this.farmName = farmName;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public List<Produce> getListedProduce() {
        return listedProduce;
    }

    public void listProduce(Produce produce) {
        if (produce == null) {
            throw new IllegalArgumentException(
                    "Produce cannot be null");
        }

        listedProduce.add(produce);
    }

    public void delistProduce(int produceId) {
        Iterator<Produce> iterator = listedProduce.iterator();

        while (iterator.hasNext()) {
            Produce produce = iterator.next();

            if (produce.getProduceId() == produceId) {
                iterator.remove();
                return;
            }
        }

        throw new IllegalArgumentException(
                "Produce not found in this farm");
    }
}
