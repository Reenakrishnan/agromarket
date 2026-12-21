
package com.agromarket.dao;

import com.agromarket.entity.Buyer;
import com.agromarket.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BuyerDAO {

    // Add a new buyer
    public boolean addBuyer(Buyer buyer) throws SQLException {

        String sql = "INSERT INTO Buyer (BuyerID, BusinessName, ContactEmail, City) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyer.getBuyerId());
            ps.setString(2, buyer.getBusinessName());
            ps.setString(3, buyer.getContactEmail());
            ps.setString(4, buyer.getCity());

            return ps.executeUpdate() > 0;
        }
    }

    // Find buyer by ID
    public Buyer getBuyerById(int buyerId) throws SQLException {

        String sql = "SELECT * FROM Buyer WHERE BuyerID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Buyer(
                    rs.getInt("BuyerID"),
                    rs.getString("BusinessName"),
                    rs.getString("ContactEmail"),
                    rs.getString("City")
                );
            }
        }

        return null;
    }

    // Get all buyers
    public List<Buyer> getAllBuyers() throws SQLException {

        List<Buyer> buyers = new ArrayList<>();

        String sql = "SELECT * FROM Buyer";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Buyer buyer = new Buyer(
                    rs.getInt("BuyerID"),
                    rs.getString("BusinessName"),
                    rs.getString("ContactEmail"),
                    rs.getString("City")
                );

                buyers.add(buyer);
            }
        }

        return buyers;
    }

    // Update buyer details
    public boolean updateBuyer(Buyer buyer) throws SQLException {

        String sql = "UPDATE Buyer SET BusinessName = ?, ContactEmail = ?, City = ? WHERE BuyerID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, buyer.getBusinessName());
            ps.setString(2, buyer.getContactEmail());
            ps.setString(3, buyer.getCity());
            ps.setInt(4, buyer.getBuyerId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete buyer
    public boolean deleteBuyer(int buyerId) throws SQLException {

        String sql = "DELETE FROM Buyer WHERE BuyerID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);

            return ps.executeUpdate() > 0;
        }
    }
}
