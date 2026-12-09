package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void loginSuccessfully() {
        System.out.println("Current URL: " + page.url());

        LoginPage login = new LoginPage(page);
        login.login();

        Assert.assertTrue(page.url().contains("/admin"), "Expected redirect to /admin after login");
        System.out.println("✅ Login Successful");
    }
}