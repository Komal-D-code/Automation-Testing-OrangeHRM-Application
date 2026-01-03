package com.orangehrm.automation.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {

    WebDriver driver;

    // ===== Dashboard Menu Locators =====

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    @FindBy(xpath = "//span[text()='Time']")
    private WebElement timeMenu;

    @FindBy(xpath = "//span[text()='Dashboard']")
    private WebElement dashboardMenu;

    @FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
    private WebElement userDropdown;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logoutLink;

    // ===== Constructor =====
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ===== Actions =====

    public void openAdmin() {
        adminMenu.click();
    }

    public void openPIM() {
        pimMenu.click();
    }

    public void openLeave() {
        leaveMenu.click();
    }

    public void openTime() {
        timeMenu.click();
    }

    public boolean isDashboardDisplayed() {
        return dashboardMenu.isDisplayed();
    }

    public void logout() {
        userDropdown.click();
        logoutLink.click();
    }
}
