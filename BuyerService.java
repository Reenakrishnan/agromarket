
package com.agromarket.service;

import com.agromarket.entity.Buyer;
import java.sql.SQLException;
import java.util.List;

public interface BuyerService {

    boolean addBuyer(Buyer buyer) throws SQLException;

    Buyer getBuyerById(int buyerId) throws SQLException;

    List<Buyer> getAllBuyers() throws SQLException;

    boolean updateBuyer(Buyer buyer) throws SQLException;

    boolean deleteBuyer(int buyerId) throws SQLException;
}
