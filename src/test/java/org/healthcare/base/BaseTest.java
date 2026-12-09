package org.healthcare.base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.healthcare.utils.ConfigReader;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Base class for all tests.
 * Handles opening the browser before each test and cleaning up afterwards.
 */
public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        playwright = Playwright.create();

        // Launch the browser chosen in config.properties (chromium, firefox, or webkit)
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(ConfigReader.isHeadless());

        String browserName = ConfigReader.getBrowser().toLowerCase();
        switch (browserName) {
            case "firefox" -> browser = playwright.firefox().launch(options);
            case "webkit" -> browser = playwright.webkit().launch(options);
            case "chromium" -> browser = playwright.chromium().launch(options);
            default -> throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }

        // Create a fresh browser tab for each test so tests don't affect each other
        context = browser.newContext();
        page = context.newPage();

        page.navigate(ConfigReader.getUrl());
        System.out.println("Opened URL: " + page.url());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        // Save a screenshot automatically whenever a test fails
        if (result.getStatus() == ITestResult.FAILURE && page != null) {
            saveFailureScreenshot(result);
        }

        closeQuietly(context);
        closeQuietly(browser);
        closeQuietly(playwright);
    }

    private void closeQuietly(AutoCloseable resource) {
        if (resource == null) {
            return;
        }
        try {
            resource.close();
        } catch (Exception e) {
            System.err.println("Error closing Playwright resource: " + e.getMessage());
        }
    }

    private void saveFailureScreenshot(ITestResult result) {
        try {
            Path folder = Paths.get("target", "screenshots");
            Files.createDirectories(folder);
            String className = result.getTestClass().getRealClass().getSimpleName();
            Path screenshotPath = folder.resolve(className + "_" + result.getName() + ".png");
            page.screenshot(new Page.ScreenshotOptions().setPath(screenshotPath).setFullPage(true));
            System.out.println("Saved failure screenshot: " + screenshotPath);
        } catch (Exception e) {
            System.err.println("Could not save screenshot: " + e.getMessage());
        }
    }
}