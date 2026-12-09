package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.models.PharmacyData;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PharmacyDeleteTest extends BaseTest {

    @Test
    public void deletePharmacy() {
        LoginPage login = new LoginPage(page);
        login.login();

        PharmacyData data = PharmacyData.uniqueSample("Delete Pharmacy");
        PharmacyPage pharmacy = new PharmacyPage(page);
        pharmacy.createPharmacy(data);

        pharmacy.deletePharmacy(data.getName());
        Assert.assertFalse(
                pharmacy.isPharmacyDisplayed(data.getName()),
                "Deleted pharmacy should no longer appear in the list"
        );
        System.out.println("✅ Pharmacy Deleted Successfully");
    }
}
