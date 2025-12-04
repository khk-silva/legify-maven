package com.automation.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Optional;
import com.automation.pages.LoginPage; 
import com.automation.factory.DriverFactory; 


public class BaseTest {

    protected WebDriver driver;
     protected LoginPage loginPage;

    @BeforeMethod
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) {
        driver = DriverFactory.initDriver(browser);
        driver.get("https://qa.app.legify.echonlabs.com/");
        loginPage = new LoginPage(driver);
    }

    // @AfterMethod
    // public void tearDown() {
    //     if (driver != null) {
    //         driver.quit();
    //     }
    // }
}
