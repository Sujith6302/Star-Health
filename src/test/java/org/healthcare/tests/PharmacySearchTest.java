package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;

public class PharmacySearchTest extends BaseTest {

    public static void main(String[] args) {

        PharmacySearchTest test = new PharmacySearchTest();

        test.setUp();

        LoginPage login = new LoginPage(test.page);
        login.login();

        System.out.println("✅ Login Successful");

        PharmacyPage pharmacy = new PharmacyPage(test.page);

        pharmacy.openPharmacy();

        pharmacy.searchPharmacy("Apollo");

        if (pharmacy.isPharmacyDisplayed("Apollo")) {

            System.out.println("✅ Pharmacy Search Successful");

        } else {

            System.out.println("❌ Pharmacy Search Failed");

        }

        test.page.waitForTimeout(3000);

        test.tearDown();

    }
}