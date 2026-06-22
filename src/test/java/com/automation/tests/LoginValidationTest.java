package com.automation.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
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

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void verifyInvalidLogin() throws InterruptedException {

        // Click Login link
        driver.findElement(By.linkText("Log in")).click();

        // Enter invalid email
        driver.findElement(By.id("Email"))
                .sendKeys("wrong@gmail.com");

        // Enter invalid password
        driver.findElement(By.id("Password"))
                .sendKeys("wrongpassword");

        // Click Login button
        driver.findElement(
                By.cssSelector("input.button-1.login-button"))
                .click();

        // Wait for error message
        WebDriverWait wait = new WebDriverWait(driver,
                Duration.ofSeconds(10));

        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".validation-summary-errors")));

        // Get actual text
        String actualText = errorMessage.getText();

        // Print error message
        System.out.println(actualText);

        // Validation
        Assert.assertTrue(
                actualText.contains("Login was unsuccessful"));

        System.out.println("Error message verified successfully.");

        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}