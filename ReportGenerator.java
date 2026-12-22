
package com.agromarket.report;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.agromarket.util.DBConnection;

public class ReportGenerator {

    // 1. Expiring Produce Report
    public void generateExpiringProduceReport() {

        String sql = "SELECT ProduceID, CropName, QuantityKG, BestBeforeDate " + "FROM produce "
                   + "WHERE BestBeforeDate BETWEEN CURDATE() "
                   + "AND DATE_ADD(CURDATE(), INTERVAL 7 DAY)";

        System.out.println("\n--- Expiring Produce Report ---");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    "Produce ID: " + rs.getInt("ProduceID")
                    + " | Crop: " + rs.getString("CropName")
                    + " | Quantity: " + rs.getDouble("QuantityKG") + " kg"
                    + " | Best Before: " + rs.getDate("BestBeforeDate")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error generating Expiring Produce Report: "
            + e.getMessage());
        }
    }


    // 2. Top-Selling Crops Report
    public void generateTopSellingCropsReport() {

        String sql = "SELECT p.CropName, "
                   + "SUM(oi.QuantityKG) AS total_sold "
                   + "FROM produce p "
                   + "JOIN orderitem oi ON p.ProduceID = oi.ProduceID "
                   + "GROUP BY p.CropName "
                   + "ORDER BY total_sold DESC";

        System.out.println("\n--- Top-Selling Crops Report ---");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    "Crop: " + rs.getString("CropName")
                    + " | Total Sold: " + rs.getDouble("total_sold") + " kg"
                );
            }

        } catch (SQLException e) {
            System.out.println("Error generating Top-Selling Crops Report: "
                               + e.getMessage());
        }
    }


    // 3. Most Profitable Farms Report
    public void generateMostProfitableFarmsReport() {

        String sql = "SELECT f.FarmName, "
                   + "SUM(oi.QuantityKG * oi.PricePerKG) AS total_profit "
                   + "FROM farm f "
                   + "JOIN produce p ON f.FarmID = p.FarmID "
                   + "JOIN orderitem oi ON p.ProduceID = oi.ProduceID "
                   + "GROUP BY f.FarmID, f.FarmName "
                   + "ORDER BY total_profit DESC";

        System.out.println("\n--- Most Profitable Farms Report ---");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    "Farm: " + rs.getString("FarmName")
                    + " | Total Sales Revenue: ₹"
                    + rs.getDouble("total_profit")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error generating Most Profitable Farms Report: "
                               + e.getMessage());
        }
    }


    // 4. Low-Stock Produce Report
    public void generateLowStockReport() {

        String sql = "SELECT ProduceID, CropName, QuantityKG "
                   + "FROM produce "
                   + "WHERE QuantityKG < 10 "
                   + "ORDER BY QuantityKG ASC";

        System.out.println("\n--- Low-Stock Produce Report ---");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    "Produce ID: " + rs.getInt("ProduceID")
                    + " | Crop: " + rs.getString("CropName")
                    + " | Available Quantity: "
                    + rs.getDouble("QuantityKG") + " kg"
                );
            }

        } catch (SQLException e) {
            System.out.println("Error generating Low-Stock Produce Report: "
                               + e.getMessage());
        }
    }


    // 5. Monthly Order Volume Report
    public void generateMonthlyOrderVolumeReport() {

        String sql = "SELECT f.Region, "
                   + "YEAR(o.OrderDate) AS order_year, "
                   + "MONTH(o.OrderDate) AS order_month, "
                   + "COUNT(DISTINCT o.OrderID) AS total_orders "
                   + "FROM `order` o "
                   + "JOIN buyer b ON o.BuyerID = b.BuyerID "
                   + "JOIN deliveryroute dr ON b.BuyerID = dr.BuyerID "
                   + "JOIN farm f ON dr.FarmID = f.FarmID "
                   + "GROUP BY f.Region, YEAR(o.OrderDate), MONTH(o.OrderDate) "
                   + "ORDER BY order_year, order_month, f.Region";

        System.out.println("\n--- Monthly Order Volume Report ---");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    "Region: " + rs.getString("Region")
                    + " | Year: " + rs.getInt("order_year")
                    + " | Month: " + rs.getInt("order_month")
                    + " | Total Orders: " + rs.getInt("total_orders")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error generating Monthly Order Volume Report: "
                               + e.getMessage());
        }
    }


    // 6. Frequent Buyers Report
    public void generateFrequentBuyersReport() {

        String sql = "SELECT b.BusinessName, b.City, "
                   + "COUNT(o.OrderID) AS total_orders, "
                   + "SUM(o.TotalAmount) AS total_spent "
                   + "FROM buyer b "
                   + "JOIN `order` o ON b.BuyerID = o.BuyerID "
                   + "GROUP BY b.BuyerID, b.BusinessName, b.City "
                   + "ORDER BY total_orders DESC, total_spent DESC";

        System.out.println("\n--- Frequent Buyers Report ---");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    "Buyer: " + rs.getString("BusinessName")
                    + " | City: " + rs.getString("City")
                    + " | Total Orders: " + rs.getInt("total_orders")
                    + " | Total Spent: ₹" + rs.getDouble("total_spent")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error generating Frequent Buyers Report: "
                               + e.getMessage());
        }
    }
}
