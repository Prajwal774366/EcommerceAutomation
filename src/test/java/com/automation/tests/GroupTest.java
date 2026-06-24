package com.automation.tests;

import org.testng.annotations.Test;

public class GroupTest {

    @Test(groups = "smoke")
    public void login() {
        System.out.println("Smoke Test: Login");
    }

    @Test(groups = "regression")
    public void addProduct() {
        System.out.println("Regression Test: Add Product");
    }

    @Test(groups = "smoke")
    public void logout() {
        System.out.println("Smoke Test: Logout");
    }
}