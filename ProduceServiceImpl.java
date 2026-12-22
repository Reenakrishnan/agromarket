
package com.agromarket.service.impl;

import com.agromarket.entity.Produce;
import com.agromarket.dao.ProduceDAO;
import com.agromarket.service.ProduceService;


import java.sql.SQLException;
import java.util.List;

public class ProduceServiceImpl implements ProduceService {

    private ProduceDAO produceDAO = new ProduceDAO();

    @Override
    public boolean addProduce(Produce produce) throws SQLException {
        return produceDAO.addProduce(produce);
    }

    @Override
    public double getQuantity(int produceId) throws SQLException {
        return produceDAO.getQuantity(produceId);
    }

    @Override
    public boolean updateQuantity(int produceId, double quantityKg)
            throws SQLException {
        return produceDAO.updateQuantity(produceId, quantityKg);
    }

    // Reserve stock for an order
    public boolean reserveStock(int produceId, double quantityKg)
            throws SQLException {

        return produceDAO.reserveStock(produceId, quantityKg);
    }

    @Override
    public List<Produce> getAllProduce() throws SQLException {
        return produceDAO.getAllProduce();
    }

    @Override
    public boolean deleteProduce(int produceId) throws SQLException {
        return produceDAO.deleteProduce(produceId);
    }
}
