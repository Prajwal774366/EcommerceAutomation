package com.automation.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class FileUploadTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/upload");
    }

    @Test
    public void uploadFile() throws InterruptedException {

        driver.findElement(By.id("file-upload"))
                .sendKeys("C:\\Users\\pajju\\OneDrive\\Desktop\\test.txt");

        driver.findElement(By.id("file-submit"))
                .click();

        System.out.println("File uploaded successfully.");

        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}