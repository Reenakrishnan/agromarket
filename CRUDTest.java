package com.agromarket;

import com.agromarket.dao.FarmDAO;

public class CRUDTest {

    public static void main(String[] args) {

        try {
            FarmDAO farmDAO = new FarmDAO();

            boolean result = farmDAO.deleteFarm(11);

            if (result) {
                System.out.println("Farm deleted successfully!");
            } else {
                System.out.println("Farm deletion failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}