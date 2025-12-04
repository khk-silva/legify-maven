package com.automation.tests;

import com.automation.pages.LoginPage;
import com.automation.pages.UserPage;
import com.automation.utils.JsonDataReader;

import lombok.extern.slf4j.Slf4j;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

@Slf4j
public class UserTest extends BaseTest {

    @BeforeMethod
    public void setUp() {
        loginPage = new LoginPage(driver);
        driver.get("https://qa.app.legify.echonlabs.com/");
    }

   /* @Test
    public void createUserTest() throws InterruptedException {
        log.info("user in createUserTest *********************");

        //LOGIN FIRST
        String username = JsonDataReader.getUsername("validUser");
        String password = JsonDataReader.getPassword("validUser");
        loginPage.loginToApp(username, password);

        // PAGE OBJECT
        UserPage userPage = new UserPage(driver);
        userPage.navigateToUserModule();
//        userPage.waitForAngular();
        userPage.clickCreateUser();

        // // READ USER DATA FROM JSON
        // String salutation = JsonDataReader.getValue("newUser", "salutation");
        // String fname = JsonDataReader.getValue("newUser", "firstName");
        // String lname = JsonDataReader.getValue("newUser", "lastName");
        // String email = JsonDataReader.getValue("newUser", "emailPrefix")
        //         + System.currentTimeMillis() + "@mail.com";
        // String country = JsonDataReader.getValue("newUser", "country");
        // String role = JsonDataReader.getValue("newUser", "role");

        // // EXECUTE FULL FLOW
        // userPage.createUser(salutation, fname, lname, email, country, role);

        // // ASSERT SUCCESS
        // String actualMessage = userPage.getSuccessMessage();
        // Assert.assertTrue(actualMessage.contains("User created"),
        //         "User creation FAILED → Success message not shown!");
    }*/

    @Test
    public void createUserTest() {
        // LOGIN
        String username = JsonDataReader.getUsername("validUser");
        String password = JsonDataReader.getPassword("validUser");
        loginPage.loginToApp(username, password);

        // USER PAGE
        UserPage userPage = new UserPage(driver);

        // Navigate and click
        userPage.navigateToUserModule();
        userPage.clickCreateUser();
    }




}
