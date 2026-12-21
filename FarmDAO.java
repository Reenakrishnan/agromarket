
package com.agromarket.dao;

import com.agromarket.entity.Farm;
import com.agromarket.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FarmDAO {

    // Add a new farm
    public boolean addFarm(Farm farm) throws SQLException {

        String sql = "INSERT INTO Farm (FarmID, FarmName, Region, OwnerName) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, farm.getFarmId());
            ps.setString(2, farm.getFarmName());
            ps.setString(3, farm.getRegion());
            ps.setString(4, farm.getOwnerName());

            return ps.executeUpdate() > 0;
        }
    }

    // Find a farm by ID
    public Farm getFarmById(int farmId) throws SQLException {

        String sql = "SELECT * FROM Farm WHERE FarmID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, farmId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Farm(
                    rs.getInt("FarmID"),
                    rs.getString("FarmName"),
                    rs.getString("Region"),
                    rs.getString("OwnerName")
                );
            }
        }

        return null;
    }

    // Get all farms
    public List<Farm> getAllFarms() throws SQLException {

        List<Farm> farms = new ArrayList<>();

        String sql = "SELECT * FROM Farm";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Farm farm = new Farm(
                    rs.getInt("FarmID"),
                    rs.getString("FarmName"),
                    rs.getString("Region"),
                    rs.getString("OwnerName")
                );

                farms.add(farm);
            }
        }

        return farms;
    }

    // Update farm details
    public boolean updateFarm(Farm farm) throws SQLException {

        String sql = "UPDATE Farm SET FarmName = ?, Region = ?, OwnerName = ? WHERE FarmID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, farm.getFarmName());
            ps.setString(2, farm.getRegion());
            ps.setString(3, farm.getOwnerName());
            ps.setInt(4, farm.getFarmId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete a farm
    public boolean deleteFarm(int farmId) throws SQLException {

        String sql = "DELETE FROM Farm WHERE FarmID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, farmId);

            return ps.executeUpdate() > 0;
        }
    }
}
