package com.orangehrm.automation.test;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.automation.pageobjects.DashboardPage;
import com.orangehrm.automation.pageobjects.LoginPage;
import com.orangehrm.automation.pageobjects.TestBase;

import utils.ConfigReader;

public class LogoutTest extends TestBase {

	
	
    @Test
    public void verifyLogoutFunctionality() {
    	
    	
    	LoginPage login = new LoginPage(driver);
        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        DashboardPage dashboard = new DashboardPage(driver);

        // Perform logout
        dashboard.logout();

        // Verify user is logged out (Login page visible)
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains("login"),
                "❌ Logout failed, login page not displayed"
        );
    }
}
