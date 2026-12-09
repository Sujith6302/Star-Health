package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.models.PharmacyData;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PharmacyUpdateLoginCredentialsTest extends BaseTest {

    @Test
    public void updateLoginCredentials() {
        LoginPage login = new LoginPage(page);
        login.login();

        PharmacyData data = PharmacyData.uniqueSample("Credentials Pharmacy");
        PharmacyPage pharmacy = new PharmacyPage(page);
        pharmacy.createPharmacy(data);

        boolean modalClosed = pharmacy.updateLoginCredentials(data.getName(), "Pharmacy@123");
        Assert.assertTrue(modalClosed, "Credentials update modal should close after submission");

        pharmacy.deletePharmacyIfPresent(data.getName());
        System.out.println("✅ Login Credentials Updated Successfully");
    }
}
