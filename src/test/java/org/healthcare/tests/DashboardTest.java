package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.pages.DashboardPage;
import org.healthcare.pages.LoginPage;

public class DashboardTest extends BaseTest {

    public static void main(String[] args) {

        DashboardTest test = new DashboardTest();

        // Open Browser
        test.setUp();

        // Login
        LoginPage login = new LoginPage(test.page);
        login.login();

        // Wait for Dashboard
        test.page.waitForURL("**/admin");

        System.out.println("Login Successful");

        // Dashboard Actions
        DashboardPage dashboard = new DashboardPage(test.page);

        dashboard.clickRegisterPharmacy();

        test.page.waitForLoadState();

        System.out.println(" ✅ Dashboard Actions Completed : " + test.page.url());

        test.page.waitForTimeout(3000);

        dashboard.clickDashboard();

        test.page.waitForTimeout(2000);

        dashboard.clickRegisterLab();

        test.page.waitForLoadState();

        test.page.waitForTimeout(3000);

        // Close Browser
        test.tearDown();

    }

}