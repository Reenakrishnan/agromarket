
package com.agromarket.service;

import com.agromarket.entity.Produce;
import java.sql.SQLException;
import java.util.List;  

public interface ProduceService {

    boolean addProduce(Produce produce) throws SQLException;

    double getQuantity(int produceId) throws SQLException;

    boolean updateQuantity(int produceId, double quantityKg)
            throws SQLException;

    // Reserve stock for an order
    boolean reserveStock(int produceId, double quantityKg)
            throws SQLException;

    List<Produce> getAllProduce() throws SQLException;

    boolean deleteProduce(int produceId) throws SQLException;
}
