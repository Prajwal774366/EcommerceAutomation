package com.automation.tests;

import org.testng.annotations.Test;

public class PriorityTest {

    @Test(priority = 1)
    public void login() {
        System.out.println("Login Successful");
    }

    @Test(priority = 2)
    public void searchProduct() {
        System.out.println("Product Search Successful");
    }

    @Test(priority = 3)
    public void logout() {
        System.out.println("Logout Successful");
    }
}