
package com.agromarket.service.impl;

import com.agromarket.entity.DeliveryRoute;
import com.agromarket.dao.DeliveryRouteDAO;
import com.agromarket.service.DeliveryRouteService;

import java.sql.SQLException;
import java.util.List;

public class DeliveryRouteServiceImpl implements DeliveryRouteService {

    private DeliveryRouteDAO deliveryRouteDAO = new DeliveryRouteDAO();

    @Override
    public boolean addRoute(DeliveryRoute route) throws SQLException {
        return deliveryRouteDAO.addRoute(route);
    }

    @Override
    public DeliveryRoute getRouteById(int routeId) throws SQLException {
        return deliveryRouteDAO.getRouteById(routeId);
    }

    @Override
    public List<DeliveryRoute> getAllRoutes() throws SQLException {
        return deliveryRouteDAO.getAllRoutes();
    }

    @Override
    public boolean updateRoute(DeliveryRoute route) throws SQLException {
        return deliveryRouteDAO.updateRoute(route);
    }

    @Override
    public boolean deleteRoute(int routeId) throws SQLException {
        return deliveryRouteDAO.deleteRoute(routeId);
    }
}
