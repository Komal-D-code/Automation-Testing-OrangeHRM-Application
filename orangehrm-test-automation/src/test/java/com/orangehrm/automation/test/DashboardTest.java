package com.orangehrm.automation.test;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.automation.pageobjects.DashboardPage;
import com.orangehrm.automation.pageobjects.LoginPage;
import com.orangehrm.automation.pageobjects.TestBase;

import utils.ConfigReader;

public class DashboardTest extends TestBase {
	
	
    @Test(priority=2)
    public void verifyDashboardAndMenus() {
    	LoginPage login = new LoginPage(driver);
        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    
    	DashboardPage dashboard = new DashboardPage(driver);

        // Verify Dashboard is displayed
        Assert.assertTrue(
                dashboard.isDashboardDisplayed(),
                "❌ Dashboard is not visible"
        );

        // Navigate through menus
        dashboard.openAdmin();
        dashboard.openPIM();
        dashboard.openLeave();
        dashboard.openTime();
        dashboard.logout();
    }

   
}
