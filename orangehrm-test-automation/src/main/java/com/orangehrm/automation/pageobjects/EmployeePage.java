package com.orangehrm.automation.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EmployeePage {

    WebDriver driver;

    // ===== Menu & Tabs =====
    @FindBy(xpath = "//a[text()='Add Employee']")
    private WebElement addEmployeeTab;

    @FindBy(xpath = "//a[text()='Employee List']")
    private WebElement employeeListTab;

    // ===== Add Employee =====
    @FindBy(name = "firstName")
    private WebElement firstName;

    @FindBy(name = "lastName")
    private WebElement lastName;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveBtn;

    // ===== Search Employee =====
    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement searchName;

    @FindBy(xpath = "//button[text()=' Search ']")
    private WebElement searchBtn;

    // ===== Constructor =====
    public EmployeePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ===== Actions =====

    public void clickAddEmployee() {
        addEmployeeTab.click();
    }

    public void addEmployee(String fName, String lName) {
        clickAddEmployee();
        firstName.sendKeys(fName);
        lastName.sendKeys(lName);
        saveBtn.click();
    }

    public void openEmployeeList() {
        employeeListTab.click();
    }

    public void searchEmployee(String name) {
        openEmployeeList();
        searchName.sendKeys(name);
        searchBtn.click();
    }
}