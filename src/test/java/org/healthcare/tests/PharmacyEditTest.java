package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.models.PharmacyData;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PharmacyEditTest extends BaseTest {

    @Test
    public void editPharmacy() {
        LoginPage login = new LoginPage(page);
        login.login();

        PharmacyData data = PharmacyData.uniqueSample("Edit Pharmacy");
        String updatedName = data.getName() + " Updated";

        PharmacyPage pharmacy = new PharmacyPage(page);
        pharmacy.createPharmacy(data);
        pharmacy.editPharmacy(data.getName(), updatedName, "Madurai");

        pharmacy.searchPharmacy(updatedName);
        Assert.assertTrue(
                pharmacy.isPharmacyDisplayed(updatedName),
                "Edited pharmacy name should appear in search results"
        );

        pharmacy.deletePharmacyIfPresent(updatedName);
        System.out.println("✅ Pharmacy Edited Successfully");
    }
}
