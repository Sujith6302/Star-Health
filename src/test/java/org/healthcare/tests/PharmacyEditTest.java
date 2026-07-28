package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;

public class PharmacyEditTest extends BaseTest {

    public static void main(String[] args) {

        PharmacyEditTest test = new PharmacyEditTest();

        test.setUp();

        LoginPage login = new LoginPage(test.page);
        login.login();

        System.out.println("✅ Login Successful");

        PharmacyPage pharmacy = new PharmacyPage(test.page);

        pharmacy.editPharmacy("Test Pharmacy");

        System.out.println("✅ Pharmacy Edited Successfully");

        test.page.waitForTimeout(5000);

        test.tearDown();
    }
}