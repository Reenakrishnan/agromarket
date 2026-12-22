package com.agromarket.service;

import com.agromarket.entity.DeliveryRoute;
import java.sql.SQLException;
import java.util.List;

public interface DeliveryRouteService {

    boolean addRoute(DeliveryRoute route) throws SQLException;

    DeliveryRoute getRouteById(int routeId) throws SQLException;

    List<DeliveryRoute> getAllRoutes() throws SQLException;

    boolean updateRoute(DeliveryRoute route) throws SQLException;

    boolean deleteRoute(int routeId) throws SQLException;
}