package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLoginTest() {
        getDriver().get("https://www.saucedemo.com/");
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginAs("standard_user", "secret_sauce");
        
        Assert.assertEquals(getDriver().getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Test(priority = 2)
    public void invalidPasswordTest() {
        getDriver().get("https://www.saucedemo.com/");
        LoginPage loginPage = new LoginPage(getDriver());
        
        // Attempt login with wrong password
        loginPage.loginAs("standard_user", "wrong_password");
        
        // Assert the error message appears
        String expectedError = "Epic sadface: Username and password do not match any user in this service";
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError, "Error message did not match!");
    }

    @Test(priority = 3)
    public void lockedOutUserTest() {
        getDriver().get("https://www.saucedemo.com/");
        LoginPage loginPage = new LoginPage(getDriver());
        
        // Attempt login with locked out user credentials
        loginPage.loginAs("locked_out_user", "secret_sauce");
        
        // Assert the specific lockout error message
        String expectedError = "Epic sadface: Sorry, this user has been locked out.";
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError, "Lockout error message did not match!");
    }
}