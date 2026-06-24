package com.automation.tests;

import com.automation.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class POMLoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void loginTest() {

        LoginPage login = new LoginPage(driver);

        login.clickLogin();

        login.enterEmail("test@gmail.com");

        login.enterPassword("Password123");

        login.clickLoginButton();

        System.out.println("POM Login executed.");
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}