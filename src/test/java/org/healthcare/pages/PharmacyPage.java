package org.healthcare.pages;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.healthcare.models.PharmacyData;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Page Object for managing Pharmacies (list, search, create, view, edit, status, credentials, verify docs, delete).
 */
public class PharmacyPage {

    private final Page page;

    // Common page locators
    private final Locator pharmaciesNavLink;
    private final Locator registerPharmacyButton;
    private final Locator searchInput;
    private final Locator submitButton;

    public PharmacyPage(Page page) {
        this.page = Objects.requireNonNull(page, "Page must not be null");
        this.pharmaciesNavLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Pharmacies"));
        this.registerPharmacyButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Register Pharmacy"));
        this.searchInput = page.getByPlaceholder("Search by name...");
        this.submitButton = page.locator("button[type='submit']");
    }

    // Finds the table row for a specific pharmacy name without fragile XPath string concatenation
    private Locator getPharmacyRow(String pharmacyName) {
        return page.locator("tr")
                .filter(new Locator.FilterOptions().setHasText(pharmacyName))
                .first();
    }

    // ---------------- Navigation & Search ----------------

    public void openPharmacy() {
        pharmaciesNavLink.click();
        searchInput.waitFor();
    }

    public void openRegisterPharmacyForm() {
        openPharmacy();
        registerPharmacyButton.click();
        page.getByPlaceholder("Apollo Pharmacy").waitFor();
    }

    public void searchPharmacy(String pharmacyName) {
        openPharmacy();
        searchInput.fill(pharmacyName);
    }

    /**
     * Creates and submits a new pharmacy with uploaded documents.
     */
    public void createPharmacy(PharmacyData data) {
        openRegisterPharmacyForm();
        fillForm(data);
        uploadDocuments();
        submit();
    }

    /**
     * Waits briefly for a pharmacy row matching the given name to appear.
     */
    public boolean isPharmacyDisplayed(String pharmacyName) {
        try {
            getPharmacyRow(pharmacyName).waitFor(new Locator.WaitForOptions().setTimeout(5000));
            return true;
        } catch (TimeoutError e) {
            return false;
        }
    }

    // ---------------- Create Pharmacy ----------------

    public void fillForm(PharmacyData data) {
        page.getByPlaceholder("Apollo Pharmacy").fill(data.getName());
        page.getByPlaceholder("DL-12345").fill(data.getDrugLicense());
        page.getByPlaceholder("22AAAAA0000A1Z5").fill(data.getGstNumber());
        page.getByPlaceholder("John Doe").fill(data.getOwnerName());
        page.getByPlaceholder("john@pharmacy.com").fill(data.getEmail());
        page.getByPlaceholder("9876543210").fill(data.getPhone());
        page.getByPlaceholder("8765432109").fill(data.getAlternatePhone());
        page.getByPlaceholder("Set custom password").fill(data.getPassword());

        fillFieldByLabel("Street", data.getStreet());
        fillFieldByLabel("City", data.getCity());
        fillFieldByLabel("State", data.getState());
        fillFieldByLabel("Pincode", data.getPincode());
        fillFieldByLabel("Latitude", data.getLatitude());
        fillFieldByLabel("Longitude", data.getLongitude());
        fillFieldByLabel("Opening Time", data.getOpeningTime());
        fillFieldByLabel("Closing Time", data.getClosingTime());
        page.getByPlaceholder("10", new Page.GetByPlaceholderOptions().setExact(true)).fill(data.getCommission());
    }

    private void fillFieldByLabel(String labelText, String value) {
        page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(labelText))
                .first()
                .locator("xpath=following::input[1]")
                .fill(value);
    }

    public void uploadDocuments() {
        Path filesDir = Paths.get("src", "test", "resources", "Files");
        Locator fileInputs = page.locator("input[type='file']");

        fileInputs.nth(0).setInputFiles(filesDir.resolve("Pharmacy Profile Photo.jpg"));
        fileInputs.nth(1).setInputFiles(filesDir.resolve("Drug License.webp"));
        fileInputs.nth(2).setInputFiles(filesDir.resolve("GST Certificate.webp"));
        fileInputs.nth(3).setInputFiles(filesDir.resolve("Owner ID.webp"));
    }

    public void submit() {
        submitButton.click();

        // Successful registration opens a "Pharmacy Created!" credentials modal over the backdrop
        Locator createdModal = page.locator("div.fixed.inset-0")
                .filter(new Locator.FilterOptions().setHasText("Pharmacy Created!"));
        createdModal.waitFor();
        createdModal.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Close").setExact(true))
                .click();

        // Wait until all modal overlays have closed
        page.waitForFunction("() => document.querySelectorAll('div.fixed.inset-0').length === 0");
    }

    // ---------------- Row Actions (View / Edit / Delete / Status / Credentials / Docs) ----------------

    public void viewPharmacy(String pharmacyName) {
        searchPharmacy(pharmacyName);
        Locator row = getPharmacyRow(pharmacyName);
        row.waitFor();
        row.locator("button[title='View & Verify Documents']").click();
        page.waitForLoadState();
    }

    public void editPharmacy(String currentName, String newName, String newCity) {
        searchPharmacy(currentName);
        Locator row = getPharmacyRow(currentName);
        row.waitFor();

        // Click the Edit button inside the matched pharmacy's row
        row.locator("button[title='Edit']").click();

        page.getByPlaceholder("Apollo Pharmacy").fill(newName);
        fillFieldByLabel("City", newCity);
        submitButton.click();
        page.locator("div.fixed.inset-0").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.DETACHED));
        page.waitForLoadState();
    }

    public void deletePharmacy(String pharmacyName) {
        searchPharmacy(pharmacyName);
        Locator row = getPharmacyRow(pharmacyName);
        row.waitFor();

        boolean[] dialogAccepted = {false};
        Consumer<Dialog> dialogHandler = dialog -> {
            dialogAccepted[0] = true;
            dialog.accept();
        };

        page.onDialog(dialogHandler);
        try {
            row.locator("button[title='Delete']").click();
        } finally {
            page.offDialog(dialogHandler);
        }

        if (!dialogAccepted[0]) {
            Locator modal = page.locator("div.fixed.inset-0");
            try {
                modal.first().waitFor(new Locator.WaitForOptions().setTimeout(2000));
                modal.first()
                        .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Delete"))
                        .click();
            } catch (TimeoutError ignored) {
                // No confirmation modal opened; row removal will be checked below
            }
        }

        // Wait until the deleted row disappears from the table
        row.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.DETACHED));
    }

    /**
     * Best-effort cleanup helper for tests; deletes the pharmacy if it exists.
     */
    public void deletePharmacyIfPresent(String pharmacyName) {
        try {
            closeOpenModalIfPresent();
            Locator modal = page.locator("div.fixed.inset-0");
            if (modal.count() > 0 && modal.first().isVisible()) {
                return;
            }
            searchPharmacy(pharmacyName);
            if (isPharmacyDisplayed(pharmacyName)) {
                deletePharmacy(pharmacyName);
            }
        } catch (RuntimeException e) {
            System.err.println("Cleanup skipped for '" + pharmacyName + "': " + e.getMessage());
        }
    }

    public boolean changePharmacyStatus(String pharmacyName) {
        searchPharmacy(pharmacyName);
        if (!isPharmacyDisplayed(pharmacyName)) {
            throw new AssertionError("Pharmacy not found: " + pharmacyName);
        }

        Locator row = getPharmacyRow(pharmacyName);
        Locator deactivateButton = row.locator("button[title='Deactivate Pharmacy']");
        deactivateButton.waitFor();
        deactivateButton.click();
        deactivateButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.DETACHED));
        return !deactivateButton.isVisible();
    }

    public boolean updateLoginCredentials(String pharmacyName, String newPassword) {
        searchPharmacy(pharmacyName);
        Locator row = getPharmacyRow(pharmacyName);
        row.waitFor();

        row.locator("button[title='Update Login Credentials']").click();
        page.getByPlaceholder("••••••••").fill(newPassword);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Update Credentials")).click();

        Locator modal = page.locator("div.fixed.inset-0");
        modal.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.DETACHED));
        return modal.count() == 0;
    }

    public int verifyDocuments(String pharmacyName) {
        searchPharmacy(pharmacyName);
        Locator row = getPharmacyRow(pharmacyName);
        row.waitFor();

        row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Verify Docs")).click();

        Locator pendingApproveButtons = page.locator("button[title='Approve Document']:not(:disabled)");
        pendingApproveButtons.first().waitFor();

        int approvedCount = 0;
        while (pendingApproveButtons.count() > 0 && approvedCount < 20) {
            int remainingBeforeClick = pendingApproveButtons.count();
            pendingApproveButtons.first().click();
            page.waitForFunction(
                    "prevCount => document.querySelectorAll(\"button[title='Approve Document']:not(:disabled)\").length < prevCount",
                    remainingBeforeClick
            );
            approvedCount++;
        }

        Locator approveOnboardingButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Approve Onboarding")
        );
        approveOnboardingButton.click();
        page.locator("div.fixed.inset-0").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.DETACHED));
        return approvedCount;
    }

    /**
     * Closes an open modal overlay if one is visible.
     */
    public void closeOpenModalIfPresent() {
        Locator modal = page.locator("div.fixed.inset-0");
        if (modal.count() == 0 || !modal.first().isVisible()) {
            return;
        }
        Locator closeButton = modal.first().getByRole(
                AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Close")
        );
        if (closeButton.count() > 0 && closeButton.first().isVisible()) {
            closeButton.first().click();
        } else {
            page.keyboard().press("Escape");
        }
        try {
            modal.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.DETACHED).setTimeout(3000));
        } catch (TimeoutError ignored) {
            // Leave state unchanged if modal uses a different dismiss control
        }
    }
}