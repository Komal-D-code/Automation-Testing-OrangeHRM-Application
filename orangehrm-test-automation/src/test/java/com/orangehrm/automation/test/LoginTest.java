package com.orangehrm.automation.test;

import org.testng.annotations.Test;

import com.orangehrm.automation.pageobjects.LoginPage;
import com.orangehrm.automation.pageobjects.TestBase;
import utils.ConfigReader;

public class LoginTest extends TestBase {

    @Test
    public void verifyLogin() {
        LoginPage login = new LoginPage(driver);
        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));
    }
}
