package com.automation.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {

    @DataProvider(name = "loginData")
    public Object[][] getData() {

        return new Object[][] {
                { "admin@gmail.com", "admin123" },
                { "user@gmail.com", "user123" },
                { "test@gmail.com", "test123" }
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String email, String password) {

        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("----------------");
    }
}