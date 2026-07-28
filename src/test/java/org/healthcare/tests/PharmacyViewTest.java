package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;

public class PharmacyViewTest extends BaseTest {

    public static void main(String[] args) {

        PharmacyViewTest test = new PharmacyViewTest();

        test.setUp();

        LoginPage login = new LoginPage(test.page);
        login.login();

        System.out.println("✅ Login Successful");

        PharmacyPage pharmacy = new PharmacyPage(test.page);

        pharmacy.viewPharmacy("Test Pharmacy");

        System.out.println("✅ Pharmacy Viewed Successfully");

        test.page.waitForTimeout(5000);

        test.tearDown();
    }
}