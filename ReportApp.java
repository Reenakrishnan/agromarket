package com.agromarket;

import com.agromarket.report.ReportGenerator;

public class ReportApp {

    public static void main(String[] args) {

        ReportGenerator report = new ReportGenerator();

        report.generateExpiringProduceReport();

        report.generateTopSellingCropsReport();

        report.generateMostProfitableFarmsReport();

        report.generateLowStockReport();

        report.generateMonthlyOrderVolumeReport();

        report.generateFrequentBuyersReport();
    }
}