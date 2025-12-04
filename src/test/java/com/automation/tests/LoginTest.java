

package com.automation.tests;

import com.automation.pages.LoginPage;
import com.automation.utils.JsonDataReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {  // <-- extend BaseTest

    @BeforeMethod
    public void setUp() {
        loginPage = new LoginPage(driver);
        driver.get("https://qa.app.legify.echonlabs.com/");
    }

    @Test
    public void validLoginTest() {
        String username = JsonDataReader.getUsername("validUser");
        String password = JsonDataReader.getPassword("validUser");

        loginPage.loginToApp(username, password);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement launchpadElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".greeting-line"))
        );

        Assert.assertTrue(launchpadElement.isDisplayed(), "Login failed: Launchpad not visible");
    }

    @Test
    public void invalidLoginTest() {
        String username = JsonDataReader.getUsername("invalidUser");
        String password = JsonDataReader.getPassword("invalidUser");

        loginPage.loginToApp(username, password);

        String actualError = loginPage.getErrorMessage();
        String expectedError = "The email address or password you entered is incorrect. Please try again.";
        Assert.assertEquals(actualError, expectedError, "Error message mismatch");
    }
}

