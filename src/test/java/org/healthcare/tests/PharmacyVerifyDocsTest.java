package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;

public class PharmacyVerifyDocsTest extends BaseTest {

    public static void main(String[] args) {

        PharmacyVerifyDocsTest test = new PharmacyVerifyDocsTest();

        test.setUp();

        try {

            LoginPage login = new LoginPage(test.page);
            login.login();

            System.out.println("✅ Login Successful");

            PharmacyPage pharmacy = new PharmacyPage(test.page);

            pharmacy.verifyDocuments("Test1 Pharmacy");

            System.out.println("✅ Pharmacy Documents Verified Successfully");

            test.page.waitForTimeout(5000);

        } finally {

            test.tearDown();
        }
    }
}