package part2.com.saucedemo.tests.login;

import org.testng.annotations.Test;

import part2.com.saucedemo.base.BaseTest;

public class LoginTest extends BaseTest {
    @Test
    public void testLoginErrorMessage() {
        loginPage.setUsername("standard_user");
        loginPage.setPassword("xyz");
        loginPage.clickLoginButton();
        String errorMsg = loginPage.getErrorMessage();
        assert errorMsg.equals("Epic sadface: Username and password do not match any user in this service");
    }
}
