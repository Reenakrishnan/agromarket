
package com.agromarket;

import java.util.Scanner;
import java.sql.SQLException;
import java.util.List;

import com.agromarket.entity.Farm;
import com.agromarket.entity.Buyer;
import com.agromarket.entity.Produce;
import com.agromarket.entity.Order;
import com.agromarket.entity.OrderItem;
import com.agromarket.entity.DeliveryRoute;

import com.agromarket.service.FarmService;
import com.agromarket.service.BuyerService;
import com.agromarket.service.ProduceService;
import com.agromarket.service.OrderService;
import com.agromarket.service.OrderItemService;
import com.agromarket.service.DeliveryRouteService;

import com.agromarket.service.impl.FarmServiceImpl;
import com.agromarket.service.impl.BuyerServiceImpl;
import com.agromarket.service.impl.ProduceServiceImpl;
import com.agromarket.service.impl.OrderServiceImpl;
import com.agromarket.service.impl.OrderItemServiceImpl;
import com.agromarket.service.impl.DeliveryRouteServiceImpl;

import com.agromarket.report.ReportGenerator;

public class MainModule {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        FarmService farmService = new FarmServiceImpl();
        BuyerService buyerService = new BuyerServiceImpl();
        ProduceService produceService = new ProduceServiceImpl();
        OrderService orderService = new OrderServiceImpl();
        OrderItemService orderItemService = new OrderItemServiceImpl();
        DeliveryRouteService deliveryRouteService =
                new DeliveryRouteServiceImpl();

        ReportGenerator reportGenerator = new ReportGenerator();

        do {
            System.out.println("\n===== AGROMARKET MANAGEMENT SYSTEM =====");
            System.out.println("1. Farm Management");
            System.out.println("2. Buyer Management");
            System.out.println("3. Produce Management");
            System.out.println("4. Order Management");
            System.out.println("5. Order Item Management");
            System.out.println("6. Delivery Route Management");
            System.out.println("7. Reports");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- FARM MANAGEMENT ---");
                    try {
                        List<Farm> farms = farmService.getAllFarms();

                        if (farms.isEmpty()) {
                            System.out.println("No farm records found.");
                        } else {
                            for (Farm farm : farms) {
                                System.out.println("-------------------------");
                                System.out.println("Farm ID: " + farm.getFarmId());
                                System.out.println("Farm Name: " + farm.getFarmName());
                                System.out.println("Region: " + farm.getRegion());
                                System.out.println("Owner Name: " + farm.getOwnerName());
                            }
                        }
                    } catch (SQLException e) {
                        System.out.println("Error retrieving farms: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("\n--- BUYER MANAGEMENT ---");
                    try {
                        List<Buyer> buyers = buyerService.getAllBuyers();

                        if (buyers.isEmpty()) {
                            System.out.println("No buyer records found.");
                        } else {
                            for (Buyer buyer : buyers) {
                                System.out.println("-------------------------");
                                System.out.println("Buyer ID: " + buyer.getBuyerId());
                                System.out.println("Business Name: " + buyer.getBusinessName());
                                System.out.println("Contact Email: " + buyer.getContactEmail());
                                System.out.println("City: " + buyer.getCity());
                            }
                        }
                    } catch (SQLException e) {
                        System.out.println("Error retrieving buyers: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("\n--- PRODUCE MANAGEMENT ---");
                    try {
                        List<Produce> produceList = produceService.getAllProduce();

                        if (produceList.isEmpty()) {
                            System.out.println("No produce records found.");
                        } else {
                            for (Produce p : produceList) {
                                System.out.println("-------------------------");
                                System.out.println("Produce ID: " + p.getProduceId());
                                System.out.println("Farm ID: " + p.getFarmId());
                                System.out.println("Crop Name: " + p.getCropName());
                                System.out.println("Quantity: " + p.getQuantityKg() + " kg");
                                System.out.println("Price per kg: " + p.getPricePerKg());
                                System.out.println("Harvest Date: " + p.getHarvestDate());
                                System.out.println("Best Before Date: " + p.getBestBeforeDate());
                            }
                        }
                    } catch (SQLException e) {
                        System.out.println("Error retrieving produce: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("\n--- ORDER MANAGEMENT ---");
                    try {
                        List<Order> orders = orderService.getAllOrders();

                        if (orders.isEmpty()) {
                            System.out.println("No order records found.");
                        } else {
                            for (Order order : orders) {
                                System.out.println("-------------------------");
                                System.out.println("Order ID: " + order.getOrderId());
                                System.out.println("Buyer ID: " + order.getBuyerId());
                                System.out.println("Order Date: " + order.getOrderDate());
                                System.out.println("Status: " + order.getStatus());
                                System.out.println("Total Amount: " + order.getTotalAmount());
                            }
                        }
                    } catch (SQLException e) {
                        System.out.println("Error retrieving orders: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("\n--- ORDER ITEM MANAGEMENT ---");
                    System.out.print("Enter Order ID: ");
                    int orderId = sc.nextInt();

                    try {
                        List<OrderItem> items =
                                orderItemService.getItemsByOrderId(orderId);

                        if (items.isEmpty()) {
                            System.out.println("No items found for Order ID: " + orderId);
                        } else {
                            for (OrderItem item : items) {
                                System.out.println("-------------------------");
                                System.out.println("Order Item ID: " + item.getOrderItemId());
                                System.out.println("Order ID: " + item.getOrderId());
                                System.out.println("Produce ID: " + item.getProduceId());
                                System.out.println("Quantity: " + item.getQuantityKg() + " kg");
                                System.out.println("Price per kg: " + item.getPricePerKg());
                                System.out.println("Subtotal: " + item.subtotal());
                            }
                        }
                    } catch (SQLException e) {
                        System.out.println("Error retrieving order items: " + e.getMessage());
                    }
                    break;

                case 6:
                    System.out.println("\n--- DELIVERY ROUTE MANAGEMENT ---");
                    try {
                        List<DeliveryRoute> routes =
                                deliveryRouteService.getAllRoutes();

                        if (routes.isEmpty()) {
                            System.out.println("No delivery routes found.");
                        } else {
                            for (DeliveryRoute route : routes) {
                                System.out.println("-------------------------");
                                System.out.println("Route ID: " + route.getRouteId());
                                System.out.println("Farm ID: " + route.getFarmId());
                                System.out.println("Buyer ID: " + route.getBuyerId());
                                System.out.println("Distance: " + route.getDistanceKm() + " km");
                                System.out.println("Estimated Hours: " + route.getEstimatedHours());
                            }
                        }
                    } catch (SQLException e) {
                        System.out.println("Error retrieving delivery routes: " + e.getMessage());
                    }
                    break;

                case 7:
                    int reportChoice;

                    do {
                        System.out.println("\n===== AGROMARKET REPORTS =====");
                        System.out.println("1. Expiring Produce Report");
                        System.out.println("2. Top-Selling Crops Report");
                        System.out.println("3. Most Profitable Farms Report");
                        System.out.println("4. Low-Stock Produce Report");
                        System.out.println("5. Monthly Order Volume Report");
                        System.out.println("6. Frequent Buyers Report");
                        System.out.println("0. Back to Main Menu");

                        System.out.print("Enter report choice: ");
                        reportChoice = sc.nextInt();

                        switch (reportChoice) {

                            case 1:
                                reportGenerator.generateExpiringProduceReport();
                                break;

                            case 2:
                                reportGenerator.generateTopSellingCropsReport();
                                break;

                            case 3:
                                reportGenerator.generateMostProfitableFarmsReport();
                                break;

                            case 4:
                                reportGenerator.generateLowStockReport();
                                break;

                            case 5:
                                reportGenerator.generateMonthlyOrderVolumeReport();
                                break;

                            case 6:
                                reportGenerator.generateFrequentBuyersReport();
                                break;

                            case 0:
                                System.out.println("Returning to main menu...");
                                break;

                            default:
                                System.out.println("Invalid report choice.");
                        }

                    } while (reportChoice != 0);

                    break;

                case 0:
                    System.out.println("Thank you for using AgroMarket!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
