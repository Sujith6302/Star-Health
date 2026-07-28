package org.healthcare.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class DashboardPage {

    private Page page;

    private Locator registerPharmacy;
    private Locator dashboard;
    private Locator registerLab;

    public DashboardPage(Page page) {

        this.page = page;

        registerPharmacy = page.getByText("Register new Pharmacy");

        dashboard = page.locator("//span[text()='Dashboard']");

        registerLab = page.getByText("Register new Lab");
    }

    public void clickRegisterPharmacy() {

        registerPharmacy.click();

    }

    public void clickDashboard() {

        dashboard.click();

    }

    public void clickRegisterLab() {

        registerLab.click();

    }

}