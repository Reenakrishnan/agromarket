
package com.agromarket.service;

import com.agromarket.entity.Farm;
import java.sql.SQLException;
import java.util.List;

public interface FarmService {

    boolean addFarm(Farm farm) throws SQLException;

    Farm getFarmById(int farmId) throws SQLException;

    List<Farm> getAllFarms() throws SQLException;

    boolean updateFarm(Farm farm) throws SQLException;

    boolean deleteFarm(int farmId) throws SQLException;
}
