package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.models.PharmacyData;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PharmacySearchTest extends BaseTest {

    @Test
    public void searchPharmacy() {
        LoginPage login = new LoginPage(page);
        login.login();

        PharmacyData data = PharmacyData.uniqueSample("Search Pharmacy");
        PharmacyPage pharmacy = new PharmacyPage(page);
        pharmacy.createPharmacy(data);

        pharmacy.searchPharmacy(data.getName());
        Assert.assertTrue(
                pharmacy.isPharmacyDisplayed(data.getName()),
                "Expected created pharmacy to appear in search results"
        );

        pharmacy.deletePharmacyIfPresent(data.getName());
        System.out.println("✅ Pharmacy Search Successful");
    }
}
