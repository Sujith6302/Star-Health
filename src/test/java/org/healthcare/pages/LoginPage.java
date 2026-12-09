package org.healthcare.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.healthcare.utils.ConfigReader;

import java.util.Objects;

public class LoginPage {

    private final Page page;
    private final Locator emailInput;
    private final Locator passwordInput;
    private final Locator loginButton;

    public LoginPage(Page page) {
        this.page = Objects.requireNonNull(page, "Page must not be null");
        this.emailInput = page.locator("input[type='email']");
        this.passwordInput = page.locator("input[type='password']");
        this.loginButton = page.locator("button[type='submit']");
    }

    public LoginPage enterEmail(String email) {
        emailInput.fill(Objects.requireNonNull(email, "Email must not be null"));
        return this;
    }

    public LoginPage enterPassword(String password) {
        passwordInput.fill(Objects.requireNonNull(password, "Password must not be null"));
        return this;
    }

    public void clickLogin() {
        loginButton.click();
    }

    public void login(String email, String password) {
        enterEmail(email)
                .enterPassword(password)
                .clickLogin();
    }

    public DashboardPage login() {
        login(ConfigReader.getUsername(), ConfigReader.getPassword());
        page.waitForURL("**/admin");
        return new DashboardPage(page);
    }

    public boolean isDisplayed() {
        return emailInput.isVisible() && passwordInput.isVisible() && loginButton.isVisible();
    }

    public boolean isLoginButtonEnabled() {
        return loginButton.isEnabled();
    }
}
