package org.healthcare.base;

import com.microsoft.playwright.*;
import org.healthcare.utils.ConfigReader;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    public void setUp() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(ConfigReader.isHeadless())
        );

        context = browser.newContext();

        page = context.newPage();

        page.navigate(ConfigReader.getUrl());

        System.out.println("Current URL : " + page.url());
    }

    public void tearDown() {

        browser.close();
        playwright.close();
    }
}