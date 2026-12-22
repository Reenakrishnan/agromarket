
package com.agromarket.service.impl;

import com.agromarket.entity.Farm;
import com.agromarket.dao.FarmDAO;
import com.agromarket.service.FarmService;

import java.sql.SQLException;
import java.util.List;

public class FarmServiceImpl implements FarmService {

    private FarmDAO farmDAO = new FarmDAO();

    @Override
    public boolean addFarm(Farm farm) throws SQLException {
        return farmDAO.addFarm(farm);
    }

    @Override
    public Farm getFarmById(int farmId) throws SQLException {
        return farmDAO.getFarmById(farmId);
    }

    @Override
    public List<Farm> getAllFarms() throws SQLException {
        return farmDAO.getAllFarms();
    }

    @Override
    public boolean updateFarm(Farm farm) throws SQLException {
        return farmDAO.updateFarm(farm);
    }

    @Override
    public boolean deleteFarm(int farmId) throws SQLException {
        return farmDAO.deleteFarm(farmId);
    }
}
