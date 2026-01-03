package com.orangehrm.automation.test;

import java.time.Duration;

import org.testng.annotations.Test;

import com.orangehrm.automation.pageobjects.DashboardPage;
import com.orangehrm.automation.pageobjects.LoginPage;
import com.orangehrm.automation.pageobjects.TestBase;
import com.orangehrm.automation.pageobjects.TimePage;

import utils.ConfigReader;

public class TimeTest extends TestBase {
	
	
    @Test
    public void viewTimeSheetTest() {
    	
    	
    	LoginPage login = new LoginPage(driver);
        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
  

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.openTime();

        TimePage time = new TimePage(driver);
        time.viewMyTimesheet();
    }
}
