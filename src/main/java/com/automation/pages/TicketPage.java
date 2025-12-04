package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TicketPage {

    WebDriver driver;
    WebDriverWait wait;

    public TicketPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // @FindBy(css  = ".menu-container__switch-menu-section ng-star-inserted")
    // private WebElement needAssistanceBtn;

    private By needAssistanceBtn = By.className("ng-star-inserted");

    @FindBy(id = "side_menu_list_item_tickets")
    private WebElement ticketModule;

    @FindBy(id = "side_menu_list_item_ico_users")
    private WebElement userModule;

    @FindBy(css = ".mat-focus-indicator.navbar__rightButton.mat-flat-button.mat-button-base.ng-star-inserted") // replace with actual selector for Open Ticket
    private WebElement openTicketBtn;

    @FindBy(id = "mat-select-value-9")
    private WebElement priorityDropdown;

    @FindBy(id = "mat-select-value-11")
    private WebElement categoryDropdown;

    @FindBy(id = "subject")
    private WebElement subjectField;

    @FindBy(id = "description")
    private WebElement descriptionField;

    @FindBy(id = "uploadFile")
    private WebElement attachmentUpload;

    @FindBy(css = ".save-button") 
    private WebElement saveBtn;

    @FindBy(css = ".toast-message") 
    private WebElement successMessage;

    // Step 1: click Need Assistance
    public void clickNeedAssistance() {
        wait.until(ExpectedConditions.elementToBeClickable(needAssistanceBtn)).click();
    }

    // Step 2: navigate to Ticket Module
    public void navigateToTicketModule() {
        wait.until(ExpectedConditions.elementToBeClickable(ticketModule)).click();
    }

    // Step 2: navigate to Ticket Module
    public void navigateToUserModule() {
        wait.until(ExpectedConditions.elementToBeClickable(userModule)).click();
    }

    // Step 3: click Open Ticket
    public void clickOpenTicket() {
        wait.until(ExpectedConditions.elementToBeClickable(openTicketBtn)).click();
    }

    // Step 4: select priority (Angular mat-select)
    public void selectPriority(String priority) {
        priorityDropdown.click();
        driver.findElement(By.xpath("//span[text()='" + priority + "']")).click();
    }

    // Step 5: select category
    public void selectCategory(String category) {
        categoryDropdown.click();
        driver.findElement(By.xpath("//span[text()='" + category + "']")).click();
    }

    // Fill subject
    public void enterSubject(String subject) {
        subjectField.sendKeys(subject);
    }

    // Fill description
    public void enterDescription(String desc) {
        descriptionField.sendKeys(desc);
    }

    // Upload attachment
    public void uploadAttachment(String filepath) {
        attachmentUpload.sendKeys(filepath);
    }

    // Click save
    public void clickSave() {
        saveBtn.click();
    }

    // Get success message
    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOf(successMessage)).getText();
    }

    // Full ticket creation flow
    public void createTicket(String priority, String category, String subject, String description, String file) {
        clickNeedAssistance();
        navigateToTicketModule();
        clickOpenTicket();

        selectPriority(priority);
        selectCategory(category);
        enterSubject(subject);
        enterDescription(description);

        if (file != null && !file.trim().isEmpty()) {
            uploadAttachment(file);
        }

        clickSave();
    }
}
