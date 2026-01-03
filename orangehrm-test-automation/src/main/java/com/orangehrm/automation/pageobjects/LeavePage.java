package com.orangehrm.automation.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeavePage {

    WebDriver driver;

    // ===== Leave Menu =====
    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    // ===== Assign Leave =====
    @FindBy(xpath = "//a[text()='Assign Leave']")
    private WebElement assignLeaveTab;

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employeeName;

    @FindBy(xpath = "//label[text()='Leave Type']/../following-sibling::div//div[text()='-- Select --']")
    private WebElement leaveTypeDropdown;

    @FindBy(xpath = "//span[text()='CAN - FMLA']")
    private WebElement leaveTypeOption;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement assignBtn;

    // ===== Constructor =====
    public LeavePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ===== Actions =====
    public void openLeaveModule() {
        leaveMenu.click();
    }

    public void assignLeave(String empName) {
        assignLeaveTab.click();
        employeeName.sendKeys(empName);
        leaveTypeDropdown.click();
        leaveTypeOption.click();
        assignBtn.click();
    }
}
