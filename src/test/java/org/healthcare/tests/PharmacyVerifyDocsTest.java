package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.models.PharmacyData;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PharmacyVerifyDocsTest extends BaseTest {

    @Test
    public void verifyDocuments() {
        LoginPage login = new LoginPage(page);
        login.login();

        PharmacyData data = PharmacyData.uniqueSample("Verify Docs Pharmacy");
        PharmacyPage pharmacy = new PharmacyPage(page);
        pharmacy.createPharmacy(data);

        int approvedCount = pharmacy.verifyDocuments(data.getName());
        Assert.assertTrue(approvedCount > 0, "Expected at least one document to be approved");

        pharmacy.deletePharmacyIfPresent(data.getName());
        System.out.println("✅ Pharmacy Documents Verified Successfully (" + approvedCount + " docs)");
    }
}
