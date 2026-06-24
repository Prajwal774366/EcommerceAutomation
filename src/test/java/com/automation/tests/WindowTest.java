package com.automation.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.util.Set;

public class WindowTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/windows");
    }

    @Test
    public void windowTest() throws InterruptedException {

        String parentWindow = driver.getWindowHandle();

        driver.findElement(
                By.linkText("Click Here"))
                .click();

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {

            driver.switchTo().window(window);
        }

        System.out.println(
                "Window Title: " + driver.getTitle());

        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}