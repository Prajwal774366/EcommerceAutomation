package com.automation.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void loginTest() throws InterruptedException {

        driver.findElement(By.linkText("Log in")).click();

        driver.findElement(By.id("Email"))
                .sendKeys("test@gmail.com");

        driver.findElement(By.id("Password"))
                .sendKeys("Password123");

        driver.findElement(By.xpath("//input[@value='Log in']"))
                .click();

        System.out.println("Login test executed successfully.");

        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}