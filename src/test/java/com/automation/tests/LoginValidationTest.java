package com.automation.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginValidationTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void verifyInvalidLogin() {

        driver.findElement(By.linkText("Log in")).click();

        driver.findElement(By.name("Email"))
                .sendKeys("wrong@gmail.com");

        driver.findElement(By.id("Password"))
                .sendKeys("wrongpassword");

        driver.findElement(By.cssSelector("input.button-1.login-button"))
                .click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("validation-summary-errors")));

        String actualText = errorMessage.getText();

        Assert.assertTrue(actualText.contains("Login was unsuccessful"));

        System.out.println("Error message verified successfully.");
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}