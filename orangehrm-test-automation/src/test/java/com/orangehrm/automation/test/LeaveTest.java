package com.orangehrm.automation.test;

import java.time.Duration;

import org.testng.annotations.Test;

import com.orangehrm.automation.pageobjects.DashboardPage;
import com.orangehrm.automation.pageobjects.LeavePage;
import com.orangehrm.automation.pageobjects.LoginPage;
import com.orangehrm.automation.pageobjects.TestBase;

import utils.ConfigReader;

public class LeaveTest extends TestBase {
	

    @Test
    public void assignLeaveTest() {
    	
    	
    	LoginPage login = new LoginPage(driver);
        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.openLeave();

        LeavePage leave = new LeavePage(driver);
        leave.assignLeave("Paul Collings");
    }
}
