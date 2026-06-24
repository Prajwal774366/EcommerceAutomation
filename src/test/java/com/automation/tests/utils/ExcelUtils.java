package com.automation.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelUtils {

    public static void readExcel() {

        try {

            FileInputStream file = new FileInputStream(
                    "C:\\Users\\pajju\\OneDrive\\Desktop\\LoginData.xlsx");

            Workbook workbook = new XSSFWorkbook(file);

            Sheet sheet = workbook.getSheetAt(0);

            System.out.println("Sheet Name: " + sheet.getSheetName());

            int rows = sheet.getLastRowNum();

            System.out.println("Total Rows: " + rows);

            for (int i = 0; i <= rows; i++) {

                Row row = sheet.getRow(i);

                if (row != null) {

                    for (int j = 0; j < row.getLastCellNum(); j++) {

                        Cell cell = row.getCell(j);

                        System.out.print(cell + "   ");
                    }

                    System.out.println();
                }
            }

            workbook.close();
            file.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}