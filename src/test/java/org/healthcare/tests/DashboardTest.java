package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.pages.DashboardPage;
import org.healthcare.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {

    @Test
    public void dashboardActions() {
        LoginPage login = new LoginPage(page);
        DashboardPage dashboard = login.login();

        Assert.assertTrue(dashboard.isLoaded(), "Dashboard should be visible after login");

        dashboard.clickRegisterPharmacy();
        dashboard.clickDashboard();
        dashboard.clickRegisterLab();

        Assert.assertTrue(page.url().contains("/admin"), "User should stay within the admin portal");
        System.out.println("✅ Dashboard Actions Completed: " + page.url());
    }
}