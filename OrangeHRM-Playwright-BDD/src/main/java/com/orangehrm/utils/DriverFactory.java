package com.orangehrm.utils;

import com.microsoft.playwright.*;

public class DriverFactory {
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;
    private static Playwright playwright;

    public static Page initializeBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();
        return page;
    }

    public static Page getPage() {
        return page;
    }

    public static void closeBrowser() {
        if (page != null) {
            page.close();
        }
        if (context != null) {
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}
