package com.orangehrm.automation.test;

import java.time.Duration;

import org.testng.annotations.Test;

import com.orangehrm.automation.pageobjects.AdminPage;
import com.orangehrm.automation.pageobjects.DashboardPage;
import com.orangehrm.automation.pageobjects.LoginPage;
import com.orangehrm.automation.pageobjects.TestBase;

import utils.ConfigReader;

public class AdminTest extends TestBase {
	 

    @Test
    public void addAndSearchAdminUser() {
    	
    	
    	LoginPage login = new LoginPage(driver);
        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        // Dashboard
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.openAdmin();

        // Admin Page
        AdminPage admin = new AdminPage(driver);
        admin.openAdminModule();

        admin.addAdminUser(
                "Paul Collings",   // Existing employee name
                "adminUser123",    // Username
                "Admin@123"        // Password
        );

        admin.searchUser("adminUser123");
    }
}
