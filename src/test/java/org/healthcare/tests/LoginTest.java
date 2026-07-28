package org.healthcare.tests;

import org.healthcare.pages.LoginPage;
import org.healthcare.base.BaseTest;

public class LoginTest extends BaseTest {

    public static void main(String[] args) {

        LoginTest test = new LoginTest();

        test.setUp();

        // Print current URL
        System.out.println("Current URL: " + test.page.url());

        LoginPage login = new LoginPage(test.page);

        login.login();

        test.page.waitForURL("**/admin");

        System.out.println("✅ Login Successful");

        test.tearDown();
    }
}