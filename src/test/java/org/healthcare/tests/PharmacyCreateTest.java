package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.models.PharmacyData;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PharmacyCreateTest extends BaseTest {

    @Test
    public void createPharmacy() {
        LoginPage login = new LoginPage(page);
        login.login();

        PharmacyData data = PharmacyData.uniqueSample("Create Pharmacy");
        PharmacyPage pharmacy = new PharmacyPage(page);
        pharmacy.createPharmacy(data);

        pharmacy.searchPharmacy(data.getName());
        Assert.assertTrue(
                pharmacy.isPharmacyDisplayed(data.getName()),
                "Created pharmacy should be visible in the pharmacy list"
        );

        pharmacy.deletePharmacyIfPresent(data.getName());
        System.out.println("✅ Pharmacy Registration Completed");
    }
}
