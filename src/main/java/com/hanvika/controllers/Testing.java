package com.hanvika.controllers;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Testing {

    public void getProductDataByProductDetailsNew(String productName, String mfgDate) {

        System.out.println("productName ::::::::::::: " + productName);
        System.out.println("mfgDate ::::::::::::: " + mfgDate);

        try {

            // Extract only date part
            String onlyDate = mfgDate.split(" ")[0];
            System.out.println("onlyDate ::::::::::::: " + onlyDate);

            Date parsedDate = null;

            // Detect date format
            if (onlyDate.contains("-")) {

                String[] parts = onlyDate.split("-");

                // yyyy-MM-dd
                if (parts[0].length() == 4) {
                    parsedDate = new SimpleDateFormat("yyyy-MM-dd").parse(onlyDate);
                }
                // dd-MM-yyyy
                else {
                    parsedDate = new SimpleDateFormat("dd-MM-yyyy").parse(onlyDate);
                }
            }

            // Convert to SQL Date
            java.sql.Date sqlDate = new java.sql.Date(parsedDate.getTime());

            System.out.println("Converted SQL Date ::::::::::::: " + sqlDate);

            String hql = "FROM CentralDB_ProductMaster "
                    + "WHERE active = 1 "
                    + "AND productName = :productName "
                    + "AND DATE(mfgDate) = :mfgDate "
                    + "ORDER BY id DESC";

            System.out.println("Generated HQL ::::::::::::: " + hql);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        Testing testing = new Testing();

        // Test cases
        testing.getProductDataByProductDetailsNew("SYNGER", "06-03-2026");
        testing.getProductDataByProductDetailsNew("SYNGER", "06-03-2026 10:20:30");

    }
}