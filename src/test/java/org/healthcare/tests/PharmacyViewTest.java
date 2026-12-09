package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.models.PharmacyData;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PharmacyViewTest extends BaseTest {

    @Test
    public void viewPharmacy() {
        LoginPage login = new LoginPage(page);
        login.login();

        PharmacyData data = PharmacyData.uniqueSample("View Pharmacy");
        PharmacyPage pharmacy = new PharmacyPage(page);
        pharmacy.createPharmacy(data);

        pharmacy.viewPharmacy(data.getName());
        Assert.assertTrue(
                page.getByText(data.getName()).first().isVisible(),
                "Pharmacy details should be visible on the view page"
        );

        pharmacy.deletePharmacyIfPresent(data.getName());
        System.out.println("✅ Pharmacy Viewed Successfully");
    }
}
