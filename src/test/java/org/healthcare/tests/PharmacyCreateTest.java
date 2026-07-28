package org.healthcare.tests;

import org.healthcare.base.BaseTest;
import org.healthcare.pages.LoginPage;
import org.healthcare.pages.PharmacyPage;

public class PharmacyCreateTest extends BaseTest {

    public static void main(String[] args) {

        PharmacyCreateTest test = new PharmacyCreateTest();

        test.setUp();

        LoginPage login = new LoginPage(test.page);
        login.login();

        System.out.println("✅ Login Successful");

        PharmacyPage pharmacy = new PharmacyPage(test.page);

        pharmacy.registerPharmacy();

        pharmacy.fillForm();

        pharmacy.uploadDocuments();

        pharmacy.submit();

        System.out.println("✅ Pharmacy Registration Completed");

        test.page.waitForTimeout(5000);

        test.tearDown();

    }
}