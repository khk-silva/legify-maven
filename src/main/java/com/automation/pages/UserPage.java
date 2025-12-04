package com.automation.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
@Slf4j
public class UserPage {

    /*WebDriver driver;
    WebDriverWait wait;

    public UserPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // --- LEFT MENU ---
    @FindBy(id = "side_menu_list_item_users")
    private WebElement userModule;

    // @FindBy(css = ".mat-focus-indicator.navbar__rightButton.mat-flat-button.mat-button-base.ng-star-inserted") 
    // private WebElement addUserButton;

    private By addUserButton = By.cssSelector(".mat-focus-indicator.navbar__rightButton.mat-flat-button.mat-button-base.ng-star-inserted");


    // --- FORM FIELDS ---
    @FindBy(id = "salutation")
    private WebElement salutationDropdown;

    @FindBy(id = "firstName")
    private WebElement firstNameField;

    @FindBy(id = "lastName")
    private WebElement lastNameField;

    @FindBy(id = "emailAddress")
    private WebElement emailField;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    // --- ROLE RADIO BUTTONS ---
    @FindBy(xpath = "//mat-radio-button//div[contains(text(),'Admin')]")
    private WebElement adminRole;

    @FindBy(xpath = "//mat-radio-button//div[contains(text(),'User')]")
    private WebElement userRole;

    // --- BUTTONS ---
    @FindBy(css = ".save-button")
    private WebElement saveBtn;

    @FindBy(css = ".toast-message")
    private WebElement successMessage;

    // ---------------- METHODS ----------------

       *//* public void navigateToUserModule() {
        WebElement fresh = wait.until(
                ExpectedConditions.refreshed(
                        ExpectedConditions.elementToBeClickable(userModule)
                )
        );
        fresh.click();
    }*//*

    *//*public void navigateToUserModule() {
        wait.until(ExpectedConditions.elementToBeClickable(userModule)).click();

        // WAIT FOR USER PAGE TO LOAD
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(text(), 'Users')]")  // change to any stable element in user module
        ));
    }*//*

    public void navigateToUserModule() {

        By menu = By.id("side_menu_list_item_users");

        WebElement module = wait.until(
                ExpectedConditions.refreshed(
                        ExpectedConditions.elementToBeClickable(menu)
                )
        );

        module.click();

    }



    //   public void clickAddUser() {
    //     System.out.println("moda kasur in the clickAddUser");
    //     log.info("moda kasur here");

    //     WebElement fresh = wait.until(
    //             ExpectedConditions.refreshed(
    //                     ExpectedConditions.elementToBeClickable(addUserButton)
    //             )
    //     );
    //     fresh.click();
    // }

    public void clickAddUser() {
    log.info("clickAddUser called");

    WebElement button = wait.until(
            ExpectedConditions.elementToBeClickable(addUserButton)
    );

    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);

    try {
        button.click();
        System.out.println("clickAddUser button is clicked");
        log.info("Button clicked normally");
    } catch (Exception e) {
        System.out.println("error occurred when clicking the addUserButton : "+e.getMessage());
        log.error("Normal click failed, using JS click", e);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }


}

    *//*public void clickCreateUser() {
//        By createUserBtn = By.xpath("//button[.//span[contains(text(),'Create New User')]]");
        By createUserBtn = By.xpath("//button[contains(., 'Create New User')]");


        WebElement button = wait.until(
                ExpectedConditions.refreshed(
                        ExpectedConditions.elementToBeClickable(createUserBtn)
                )
        );
        button.click();
    }*//*

    public void clickCreateUser() {
        By createUserBtn = By.xpath("//button[contains(., 'Create New User')]");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        // Wait until button is present AND enabled
        WebElement btn = wait.until(driver -> {
            WebElement element = driver.findElement(createUserBtn);
            if (element.isDisplayed() && element.isEnabled()) {
                return element;
            } else {
                return null;
            }
        });

        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);

        // Click
        try {
            btn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }
    }







    public void selectSalutation(String salutation) {
        salutationDropdown.click();
        driver.findElement(By.xpath("//span[text()='" + salutation + "']")).click();
    }

    public void enterFirstName(String fname) {
        firstNameField.sendKeys(fname);
    }

    public void enterLastName(String lname) {
        lastNameField.sendKeys(lname);
    }

    public void enterEmail(String email) {
        emailField.sendKeys(email);
    }

    public void selectCountry(String country) {
        countryDropdown.click();
        driver.findElement(By.xpath("//span[text()='" + country + "']")).click();
    }

    public void selectRole(String role) {
        if (role.equalsIgnoreCase("admin")) {
            adminRole.click();
        } else {
            userRole.click();
        }
    }

    public void clickSave() {
        saveBtn.click();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOf(successMessage)).getText();
    }

    // FULL FLOW
    public void createUser(String salutation, String fname, String lname, String email, String country, String role) {

        log.info("moda kasur in the createUser. ******************************");
        navigateToUserModule();
        clickCreateUser();

        selectSalutation(salutation);
        enterFirstName(fname);
        enterLastName(lname);
        enterEmail(email);
        selectCountry(country);
        selectRole(role);

        clickSave();
    }

    public void waitForAngular() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeAsyncScript(
                "var callback = arguments[arguments.length - 1];" +
                        "if (window.getAllAngularRootElements().length) {" +
                        "  angular.element(document.body).injector().get('$browser')" +
                        ".notifyWhenNoOutstandingRequests(callback);" +
                        "} else { callback(); }"
        );
    }*/

    private WebDriver driver;
    private WebDriverWait wait;

    // -------------------------
    // Locators
    // -------------------------
    private By userModuleMenu = By.id("side_menu_list_item_users");
    private By userHeader = By.cssSelector("span[data-testid='header_title_name']");
    private By createUserButton = By.xpath("//button[contains(., 'Create New User')]");

    // -------------------------
    // Constructor
    // -------------------------
    public UserPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // default 15s
    }

    // -------------------------
    // Navigate to Users Module
    // -------------------------
    public void navigateToUserModule() {
        // Click the Users menu (fresh element lookup to avoid stale)
        WebElement menu = wait.until(driver -> {
            WebElement element = driver.findElement(userModuleMenu);
            return (element.isDisplayed() && element.isEnabled()) ? element : null;
        });

        menu.click();

        // Optional short pause for Angular component initialization
        try {
            Thread.sleep(500); // 0.5s
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Wait until Users header is visible (Angular SPA safe)
        wait.until(driver -> {
            WebElement header = driver.findElement(userHeader);
            return header.isDisplayed() ? header : null;
        });
    }

    // -------------------------
    // Click "Create New User" button
    // -------------------------
    public void clickCreateUser() {
        // Retry/polling to ensure Angular click handler is attached
        int attempts = 0;
        while (attempts < 10) { // retry up to 10 times
            try {
                WebElement btn = driver.findElement(createUserButton);
                if (btn.isDisplayed() && btn.isEnabled()) {
                    // Scroll into view
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);

                    // Try click, fallback to JS click if needed
                    try {
                        btn.click();
                    } catch (Exception e) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
                    }
                    return; // success
                }
            } catch (Exception ignored) {
            }

            // Wait before retry
            try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
            attempts++;
        }

        throw new RuntimeException("Failed to click 'Create New User' button after retries");
    }

    // -------------------------
    // Optional: Wait until Create User button is ready
    // -------------------------
    public void waitForCreateUserButton() {
        wait.until(driver -> {
            WebElement btn = driver.findElement(createUserButton);
            return (btn.isDisplayed() && btn.isEnabled()) ? btn : null;
        });
    }
}
