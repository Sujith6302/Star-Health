package org.healthcare.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import java.nio.file.Paths;

public class PharmacyPage {

    private Page page;

    public PharmacyPage(Page page) {
        this.page = page;
    }

    // Open Pharmacy
    public void openPharmacy() {
        page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Pharmacies")).click();
        page.waitForLoadState();
    }

    // Register Pharmacy
    public void registerPharmacy() {
        openPharmacy();
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Register Pharmacy")).click();
        page.waitForLoadState();
    }

    // Fill Form
    public void fillForm() {
        page.getByPlaceholder("Apollo Pharmacy").fill("Test Pharmacy");
        page.getByPlaceholder("DL-12345").fill("DL123456");
        page.getByPlaceholder("22AAAAA0000A1Z5").fill("33BBBBB1111B2Z6");
        page.getByPlaceholder("John Doe").fill("Sujith");
        page.getByPlaceholder("john@pharmacy.com").fill("apollo13@gmail.com");
        page.getByPlaceholder("9876543210").fill("9876543210");
        page.getByPlaceholder("8765432109").fill("9123456789");
        page.getByPlaceholder("Set custom password").fill("Admin@123");
        page.locator("//label[contains(text(),'Street')]/following::input[1]").fill("Anna Nagar");
        page.locator("//label[contains(text(),'City')]/following::input[1]").fill("Chennai");
        page.locator("//label[contains(text(),'State')]/following::input[1]").fill("Tamil Nadu");
        page.locator("//label[contains(text(),'Pincode')]/following::input[1]").fill("600001");
        page.locator("//label[contains(text(),'Latitude')]/following::input[1]").fill("12.9716");
        page.locator("//label[contains(text(),'Longitude')]/following::input[1]").fill("77.5946");
        page.locator("//label[contains(text(),'Opening Time')]/following::input[1]").fill("09:00");
        page.locator("//label[contains(text(),'Closing Time')]/following::input[1]").fill("21:00");
    }

    // Upload Documents
    public void uploadDocuments() {
        page.locator("input[type='file']").nth(0).setInputFiles(Paths.get("src/test/resources/Files/Pharmacy Profile Photo.jpg"));
        page.locator("input[type='file']").nth(1).setInputFiles(Paths.get("src/test/resources/Files/Drug License.webp"));
        page.locator("input[type='file']").nth(2).setInputFiles(Paths.get("src/test/resources/Files/GST Certificate.webp"));
        page.locator("input[type='file']").nth(3).setInputFiles(Paths.get("src/test/resources/Files/Owner ID.webp"));
    }

    // Submit Form
    public void submit() {
        page.locator("//button[@type='submit']").click();
        page.waitForLoadState();
    }

    // Search Pharmacy
    public void searchPharmacy(String pharmacyName) {
        openPharmacy();
        page.getByPlaceholder("Search by name...").fill(pharmacyName);
        page.waitForTimeout(2000);
    }

    // Verify Search Result
    public boolean isPharmacyDisplayed(String pharmacyName) {
        return page.locator("//tr[contains(.,'" + pharmacyName + "')]").isVisible();
    }

    // View Pharmacy
    public void viewPharmacy(String pharmacyName) {
        openPharmacy();
        searchPharmacy(pharmacyName);
        page.locator("//tr[contains(.,'" + pharmacyName + "')]//button[@title='View & Verify Documents']")
                .click();
        page.waitForLoadState();
        System.out.println("✅ Pharmacy View Opened");
    }

    // Edit Pharmacy
    public void editPharmacy(String pharmacyName) {
        openPharmacy();
        searchPharmacy(pharmacyName);
        page.waitForLoadState();
        page.locator("//button[@title='Edit']").first().click();
        page.getByPlaceholder("Apollo Pharmacy").fill("Test1 Pharmacy ");
        page.locator("//label[contains(text(),'City')]/following::input[1]").fill("Madurai");
        page.locator("//button[@type='submit']").click();
        page.waitForTimeout(3000);
    }

    // Delete Pharmacy
    public void deletePharmacy(String pharmacyName) {
        openPharmacy();
        searchPharmacy(pharmacyName);
        page.locator("//tr[contains(.,'" + pharmacyName + "')]//button[@title='Delete']").click();
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Delete")).click();
        page.waitForTimeout(2000);
        System.out.println("✅ Pharmacy Deleted");
    }

    // Change Status
    public void changePharmacyStatus(String pharmacyName) {
        openPharmacy();
        searchPharmacy(pharmacyName);
        page.waitForTimeout(2000);
        if (page.locator("//tr[td[contains(text(),'" + pharmacyName + "')]]").count() > 0) {
            page.locator("//tr[td[contains(text(),'" + pharmacyName + "')]]//button[@title='Deactivate Pharmacy']")
                    .click();
            page.waitForLoadState();
            System.out.println("✅ Pharmacy Status Changed Successfully");
        } else {
            System.out.println("❌ Pharmacy Not Found");
        }
    }

    // Update Login Credentials
    public void updateLoginCredentials(String pharmacyName) {
        openPharmacy();
        searchPharmacy(pharmacyName);
        page.locator("//tr[contains(.,'" + pharmacyName + "')]//button[@title='Update Login Credentials']")
                .click();
        page.waitForLoadState();
        page.getByPlaceholder("••••••••").fill("Pharmacy@123");
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Update Credentials")).click();
        System.out.println("✅ Pharmacy Login Credentials Updated");
    }

    // Verify Documents
    public void verifyDocuments(String pharmacyName) {
        openPharmacy();
        searchPharmacy(pharmacyName);
        page.waitForTimeout(2000);
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Verify Docs")
        ).click();
        page.waitForLoadState();
        page.locator("//button[@title='Approve Document']").nth(0).click();
        page.locator("//button[@title='Approve Document']").nth(1).click();
        page.locator("//button[@title='Approve Document']").nth(2).click();

        System.out.println("Verify Documents Page Opened");
    }
}