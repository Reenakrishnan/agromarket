
package com.agromarket.dao;

import com.agromarket.entity.DeliveryRoute;
import com.agromarket.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeliveryRouteDAO {

    // Add a new delivery route
    public boolean addRoute(DeliveryRoute route) throws SQLException {

        String sql = "INSERT INTO deliveryroute " +
                "(RouteID, FarmID, BuyerID, DistanceKM, EstimatedHours) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, route.getRouteId());
            ps.setInt(2, route.getFarmId());
            ps.setInt(3, route.getBuyerId());
            ps.setDouble(4, route.getDistanceKm());
            ps.setDouble(5, route.getEstimatedHours());

            return ps.executeUpdate() > 0;
        }
    }

    // Find route by ID
    public DeliveryRoute getRouteById(int routeId) throws SQLException {

        String sql = "SELECT * FROM deliveryroute WHERE RouteID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, routeId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new DeliveryRoute(
                        rs.getInt("RouteID"),
                        rs.getInt("FarmID"),
                        rs.getInt("BuyerID"),
                        rs.getDouble("DistanceKM"),
                        rs.getDouble("EstimatedHours")
                    );
                }
            }
        }

        return null;
    }

    // Get all delivery routes
    public List<DeliveryRoute> getAllRoutes() throws SQLException {

        List<DeliveryRoute> routes = new ArrayList<>();

        String sql = "SELECT * FROM deliveryroute";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                DeliveryRoute route = new DeliveryRoute(
                    rs.getInt("RouteID"),
                    rs.getInt("FarmID"),
                    rs.getInt("BuyerID"),
                    rs.getDouble("DistanceKM"),
                    rs.getDouble("EstimatedHours")
                );

                routes.add(route);
            }
        }

        return routes;
    }

    // Update route details
    public boolean updateRoute(DeliveryRoute route) throws SQLException {

        String sql = "UPDATE deliveryroute SET FarmID = ?, BuyerID = ?, " +
                "DistanceKM = ?, EstimatedHours = ? WHERE RouteID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, route.getFarmId());
            ps.setInt(2, route.getBuyerId());
            ps.setDouble(3, route.getDistanceKm());
            ps.setDouble(4, route.getEstimatedHours());
            ps.setInt(5, route.getRouteId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete a delivery route
    public boolean deleteRoute(int routeId) throws SQLException {

        String sql = "DELETE FROM deliveryroute WHERE RouteID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, routeId);

            return ps.executeUpdate() > 0;
        }
    }
}
