package com.orangehrm.automation.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage {

    WebDriver driver;

    // ===== Locators =====

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "//button[text()=' Add ']")
    private WebElement addBtn;

    @FindBy(xpath = "//label[text()='User Role']/../following-sibling::div//div[text()='-- Select --']")
    private WebElement userRoleDropdown;

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminRole;

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employeeName;

    @FindBy(xpath = "//label[text()='Status']/../following-sibling::div//div[text()='-- Select --']")
    private WebElement statusDropdown;

    @FindBy(xpath = "//span[text()='Enabled']")
    private WebElement enabledStatus;

    @FindBy(xpath = "//label[text()='Username']/../following-sibling::div/input")
    private WebElement username;

    @FindBy(xpath = "//label[text()='Password']/../following-sibling::div/input")
    private WebElement password;

    @FindBy(xpath = "//label[text()='Confirm Password']/../following-sibling::div/input")
    private WebElement confirmPassword;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveBtn;

    @FindBy(xpath = "//input[@placeholder='Search']")
    private WebElement searchUsername;

    @FindBy(xpath = "//button[text()=' Search ']")
    private WebElement searchBtn;

    // ===== Constructor =====
    public AdminPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ===== Actions =====

    public void openAdminModule() {
        adminMenu.click();
    }

    public void addAdminUser(String empName, String user, String pass) {

        addBtn.click();

        userRoleDropdown.click();
        adminRole.click();

        employeeName.sendKeys(empName);

        statusDropdown.click();
        enabledStatus.click();

        username.sendKeys(user);
        password.sendKeys(pass);
        confirmPassword.sendKeys(pass);

        saveBtn.click();
    }

    public void searchUser(String user) {
        searchUsername.sendKeys(user);
        searchBtn.click();
    }
}
