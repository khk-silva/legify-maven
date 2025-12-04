package com.automation.tests;

import com.automation.pages.LoginPage;
import com.automation.pages.TicketPage;
import com.automation.utils.JsonDataReader;
import com.automation.utils.TicketDataReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class TicketTest {

    WebDriver driver;
    LoginPage loginPage;
    TicketPage ticketPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://qa.app.legify.echonlabs.com/");

        // Login before each test
        loginPage = new LoginPage(driver);
        String username = JsonDataReader.getUsername("validUser");
        String password = JsonDataReader.getPassword("validUser");

        loginPage.loginToApp(username, password);
    }

    @Test
    public void createNewTicket() {

        ticketPage = new TicketPage(driver);

        // Now call your methods
       // ticketPage.clickNeedAssistance();
        //ticketPage.navigateToTicketModule();
        //ticketPage.clickOpenTicket();
       // ticketPage.navigateToUserModule();

        // ticketPage.createTicket(
        //         TicketDataReader.getPriority("ticket1"),
        //         TicketDataReader.getCategory("ticket1"),
        //         TicketDataReader.getSubject("ticket1"),
        //         TicketDataReader.getDescription("ticket1"),
        //         TicketDataReader.getAttachment("ticket1")
        // );

        // // Validate ticket creation
        // String successMessage = ticketPage.getSuccessMessage();
        // Assert.assertTrue(successMessage.contains("Ticket Created"), 
        //         "Ticket NOT created successfully!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
