package com.orangehrm.automation.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TimePage {

    WebDriver driver;

    // ===== Time Menu =====
    @FindBy(xpath = "//span[text()='Time']")
    private WebElement timeMenu;

    // ===== Timesheets =====
    @FindBy(xpath = "//a[text()='Timesheets']")
    private WebElement timesheetsTab;

    @FindBy(xpath = "//a[text()='My Timesheets']")
    private WebElement myTimesheets;

    @FindBy(xpath = "//button[text()=' View ']")
    private WebElement viewBtn;

    // ===== Constructor =====
    public TimePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ===== Actions =====
    public void openTimeModule() {
        timeMenu.click();
    }

    public void viewMyTimesheet() {
        timesheetsTab.click();
        myTimesheets.click();
        viewBtn.click();
    }
}
