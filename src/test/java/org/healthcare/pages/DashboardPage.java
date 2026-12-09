package org.healthcare.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import java.util.Objects;

public class DashboardPage {

    private final Page page;
    private final Locator registerPharmacyLink;
    private final Locator dashboardLink;
    private final Locator registerLabLink;

    public DashboardPage(Page page) {
        this.page = Objects.requireNonNull(page, "Page must not be null");
        this.registerPharmacyLink = page.getByText("Register new Pharmacy");
        this.dashboardLink = page.locator("span").getByText("Dashboard", new Locator.GetByTextOptions().setExact(true));
        this.registerLabLink = page.getByText("Register new Lab");
    }

    public boolean isLoaded() {
        try {
            dashboardLink.waitFor(new Locator.WaitForOptions().setTimeout(10_000));
            return dashboardLink.isVisible();
        } catch (TimeoutError e) {
            return false;
        }
    }

    public void clickRegisterPharmacy() {
        registerPharmacyLink.click();
    }

    public void clickDashboard() {
        dashboardLink.click();
    }

    public void clickRegisterLab() {
        registerLabLink.click();
    }
}