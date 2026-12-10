package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "TC-LOGIN-01")
    public void validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertEquals(dashboardPage.getTitle(), "Dashboard");
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
                {"TC-LOGIN-02", "Admin", "wrongpass123"},
                {"TC-LOGIN-03", "wronguser", "admin123"},
                {"TC-LOGIN-09", "wronguser", "wrongpass123"}
        };
    }


    @Test(dataProvider = "invalidCredentials")
    public void invalidLogin(String testCaseId, String username, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getInvalidCredentialsMessage(), "Invalid credentials",
                testCaseId + " : message inattendu");
        Assert.assertTrue(loginPage.isOnLoginPage());
    }


    @Test(description = "TC-LOGIN-04")
    public void emptyUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getUsernameRequiredMessage(), "Required");
        Assert.assertTrue(loginPage.isOnLoginPage());

    }

    @Test(description = "TC-LOGIN-05")
    public void emptyPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getPasswordRequiredMessage(), "Required");
        Assert.assertTrue(loginPage.isOnLoginPage());

    }

    @Test(description = "TC-LOGIN-06")
    public void emptyLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getUsernameRequiredMessage(), "Required");
        Assert.assertEquals(loginPage.getPasswordRequiredMessage(), "Required");
        Assert.assertTrue(loginPage.isOnLoginPage());

    }
}
