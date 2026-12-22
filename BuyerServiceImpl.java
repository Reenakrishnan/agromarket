
package com.agromarket.service.impl;

import com.agromarket.entity.Buyer;
import com.agromarket.dao.BuyerDAO;
import com.agromarket.service.BuyerService;

import java.sql.SQLException;
import java.util.List;

public class BuyerServiceImpl implements BuyerService {

    private BuyerDAO buyerDAO = new BuyerDAO();

    @Override
    public boolean addBuyer(Buyer buyer) throws SQLException {
        return buyerDAO.addBuyer(buyer);
    }

    @Override
    public Buyer getBuyerById(int buyerId) throws SQLException {
        return buyerDAO.getBuyerById(buyerId);
    }

    @Override
    public List<Buyer> getAllBuyers() throws SQLException {
        return buyerDAO.getAllBuyers();
    }

    @Override
    public boolean updateBuyer(Buyer buyer) throws SQLException {
        return buyerDAO.updateBuyer(buyer);
    }

    @Override
    public boolean deleteBuyer(int buyerId) throws SQLException {
        return buyerDAO.deleteBuyer(buyerId);
    }
}
