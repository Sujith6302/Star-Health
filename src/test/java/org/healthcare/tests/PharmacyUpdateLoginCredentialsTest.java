package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;

public class PharmacyUpdateLoginCredentialsTest extends BaseTest {

    public static void main(String[] args) {

        PharmacyUpdateLoginCredentialsTest test = new PharmacyUpdateLoginCredentialsTest();

        // Launch Browser
        test.setUp();

        // Login
        LoginPage login = new LoginPage(test.page);
        login.login();

        System.out.println("✅ Login Successful");

        // Pharmacy Page
        PharmacyPage pharmacy = new PharmacyPage(test.page);

        // Update Login Credentials
        pharmacy.updateLoginCredentials("Apollo Pharmacy");

        System.out.println("✅ Login Credentials Updated Successfully");

        test.page.waitForTimeout(5000);

        // Close Browser
        test.tearDown();
    }
}