package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;

public class PharmacyStatusTest extends BaseTest {

    public static void main(String[] args) {

        PharmacyStatusTest test = new PharmacyStatusTest();

        // Launch Browser
        test.setUp();

        // Login
        LoginPage login = new LoginPage(test.page);
        login.login();

        System.out.println("✅ Login Successful");

        // Open Pharmacy Page
        PharmacyPage pharmacy = new PharmacyPage(test.page);

        // Change Pharmacy Status
        pharmacy.changePharmacyStatus("Apollo Pharmacy Updated");

        System.out.println("✅ Pharmacy Status Changed Successfully");

        test.page.waitForTimeout(5000);

        // Close Browser
        test.tearDown();
    }
}