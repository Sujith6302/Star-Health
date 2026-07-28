package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;

public class PharmacyDeleteTest extends BaseTest {

    public static void main(String[] args) {

        PharmacyDeleteTest test = new PharmacyDeleteTest();

        test.setUp();

        LoginPage login = new LoginPage(test.page);
        login.login();

        PharmacyPage pharmacy = new PharmacyPage(test.page);

        pharmacy.deletePharmacy("Test1 Pharmacy");

        test.page.waitForTimeout(5000);

        test.tearDown();
    }
}