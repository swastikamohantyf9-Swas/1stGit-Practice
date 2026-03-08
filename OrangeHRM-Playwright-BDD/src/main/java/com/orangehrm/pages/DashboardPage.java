package com.orangehrm.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

public class DashboardPage {
    private Page page;

    // Locators
    private final String DASHBOARD_HEADING = "h6:has-text('Dashboard')";
    private final String WELCOME_TEXT = ".oxd-userdropdown-name";
    private final String ADMIN_MENU = "a[href*='admin']";
    private final String PIM_MENU = "a[href*='pim']";

    public DashboardPage(Page page) {
        this.page = page;
    }

    public boolean isDashboardDisplayed() {
        try {
            page.waitForSelector(DASHBOARD_HEADING, new Page.WaitForSelectorOptions().setTimeout(10000));
            return page.isVisible(DASHBOARD_HEADING);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isUserLoggedIn() {
        try {
            return page.isVisible(WELCOME_TEXT);
        } catch (Exception e) {
            return false;
        }
    }

    public void clickAdminMenu() {
        page.click(ADMIN_MENU);
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    public void clickPIMMenu() {
        page.click(PIM_MENU);
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    public String getCurrentURL() {
        return page.url();
    }
}
