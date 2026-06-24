package com.automation.tests;

import com.automation.utils.ExcelUtils;
import org.testng.annotations.Test;

public class ExcelTest {

    @Test
    public void readExcelData() {

        ExcelUtils.readExcel();

        System.out.println("Excel data read successfully.");
    }
}