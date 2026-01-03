package com.orangehrm.automation.test;

import java.time.Duration;

import org.testng.annotations.Test;

import com.orangehrm.automation.pageobjects.DashboardPage;
import com.orangehrm.automation.pageobjects.EmployeePage;
import com.orangehrm.automation.pageobjects.LoginPage;
import com.orangehrm.automation.pageobjects.TestBase;

import utils.ConfigReader;

public class EmployeeTest extends TestBase {
	 

    @Test
    public void addAndSearchEmployee() {
    	
    	
    	LoginPage login = new LoginPage(driver);
        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        // Open PIM module
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.openPIM();

        // Employee actions
        EmployeePage employee = new EmployeePage(driver);
        employee.addEmployee("Komal", "Dhole");
        employee.searchEmployee("Komal");
    }
}
