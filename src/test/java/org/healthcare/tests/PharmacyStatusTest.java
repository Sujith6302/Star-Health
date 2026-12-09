package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.models.PharmacyData;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PharmacyStatusTest extends BaseTest {

    @Test
    public void changePharmacyStatus() {
        LoginPage login = new LoginPage(page);
        login.login();

        PharmacyData data = PharmacyData.uniqueSample("Status Pharmacy");
        PharmacyPage pharmacy = new PharmacyPage(page);
        pharmacy.createPharmacy(data);
        pharmacy.verifyDocuments(data.getName());

        boolean deactivated = pharmacy.changePharmacyStatus(data.getName());
        Assert.assertTrue(deactivated, "Deactivate button should no longer be visible after status change");

        pharmacy.deletePharmacyIfPresent(data.getName());
        System.out.println("✅ Pharmacy Status Changed Successfully");
    }
}
