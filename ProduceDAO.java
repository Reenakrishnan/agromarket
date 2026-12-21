
package com.agromarket.dao;

import com.agromarket.entity.Produce;
import com.agromarket.entity.Perishable;
import com.agromarket.entity.NonPerishable;
import com.agromarket.util.DatabaseContext;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProduceDAO {

    // Add new produce
    public boolean addProduce(Produce produce) throws SQLException {

        String sql = "INSERT INTO produce " +
                "(ProduceID, FarmID, CropName, QuantityKG, PricePerKG, HarvestDate, BestBeforeDate) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, produce.getProduceId());
            ps.setInt(2, produce.getFarmId());
            ps.setString(3, produce.getCropName());
            ps.setDouble(4, produce.getQuantityKg());
            ps.setDouble(5, produce.getPricePerKg());
            ps.setDate(6, Date.valueOf(produce.getHarvestDate()));

            if (produce.getBestBeforeDate() != null) {
                ps.setDate(7, Date.valueOf(produce.getBestBeforeDate()));
            } else {
                ps.setNull(7, Types.DATE);
            }

            return ps.executeUpdate() > 0;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Get produce quantity
    public double getQuantity(int produceId) throws SQLException {

        String sql = "SELECT QuantityKG FROM produce WHERE ProduceID = ?";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, produceId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("QuantityKG");
                }
            }

            return -1;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Update produce quantity
    public boolean updateQuantity(int produceId, double quantityKg)
            throws SQLException {

        if (quantityKg < 0) {
            throw new IllegalArgumentException(
                    "Produce quantity cannot be negative");
        }

        String sql = "UPDATE produce SET QuantityKG = ? WHERE ProduceID = ?";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, quantityKg);
            ps.setInt(2, produceId);

            return ps.executeUpdate() > 0;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Reserve produce stock for an order
    public boolean reserveStock(int produceId, double quantityKg)
            throws SQLException {

        if (quantityKg <= 0) {
            throw new IllegalArgumentException(
                    "Order quantity must be greater than zero");
        }

        String sql = "UPDATE produce " +
                "SET QuantityKG = QuantityKG - ? " +
                "WHERE ProduceID = ? AND QuantityKG >= ?";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, quantityKg);
            ps.setInt(2, produceId);
            ps.setDouble(3, quantityKg);

            return ps.executeUpdate() > 0;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Get produce by ID
    public Produce getProduceById(int produceId) throws SQLException {

        String sql = "SELECT * FROM produce WHERE ProduceID = ?";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, produceId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    java.sql.Date bestBefore = rs.getDate("BestBeforeDate");

                    Produce produce;

                    if (bestBefore == null) {
                        produce = new NonPerishable();
                    } else {
                        produce = new Perishable();
                    }

                    produce.setProduceId(rs.getInt("ProduceID"));
                    produce.setFarmId(rs.getInt("FarmID"));
                    produce.setCropName(rs.getString("CropName"));
                    produce.setQuantityKg(rs.getDouble("QuantityKG"));
                    produce.setPricePerKg(rs.getDouble("PricePerKG"));
                    produce.setHarvestDate(
                            rs.getDate("HarvestDate").toLocalDate());

                    if (bestBefore != null) {
                        produce.setBestBeforeDate(bestBefore.toLocalDate());
                    }

                    return produce;
                }

                return null;
            }

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Get all produce records
    public List<Produce> getAllProduce() throws SQLException {

        List<Produce> produceList = new ArrayList<>();

        String sql = "SELECT * FROM produce";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                java.sql.Date bestBefore = rs.getDate("BestBeforeDate");

                Produce produce;

                if (bestBefore == null) {
                    produce = new NonPerishable();
                } else {
                    produce = new Perishable();
                }

                produce.setProduceId(rs.getInt("ProduceID"));
                produce.setFarmId(rs.getInt("FarmID"));
                produce.setCropName(rs.getString("CropName"));
                produce.setQuantityKg(rs.getDouble("QuantityKG"));
                produce.setPricePerKg(rs.getDouble("PricePerKG"));
                produce.setHarvestDate(
                        rs.getDate("HarvestDate").toLocalDate());

                if (bestBefore != null) {
                    produce.setBestBeforeDate(bestBefore.toLocalDate());
                }

                produceList.add(produce);
            }

            return produceList;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }

    // Delete produce
    public boolean deleteProduce(int produceId) throws SQLException {

        String sql = "DELETE FROM produce WHERE ProduceID = ?";

        Connection con = DatabaseContext.getConnection();
        boolean closeConnection = !DatabaseContext.isTransactionActive();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, produceId);

            return ps.executeUpdate() > 0;

        } finally {
            if (closeConnection) {
                con.close();
            }
        }
    }
}
