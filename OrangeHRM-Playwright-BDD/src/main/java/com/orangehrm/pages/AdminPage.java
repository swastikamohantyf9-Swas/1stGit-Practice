package com.orangehrm.pages;

import com.microsoft.playwright.Page;

public class AdminPage {
    private Page page;

    // Locators
    private final String ADMIN_HEADING = "h6:has-text('Admin')";
    private final String USER_MANAGEMENT = ".oxd-table";
    private final String USER_SEARCH_INPUT = "input[placeholder='Type for hints...']";

    public AdminPage(Page page) {
        this.page = page;
    }

    public boolean isAdminPageDisplayed() {
        try {
            page.waitForSelector(ADMIN_HEADING, new Page.WaitForSelectorOptions().setTimeout(10000));
            return page.isVisible(ADMIN_HEADING);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isUserManagementSectionVisible() {
        try {
            return page.isVisible(USER_MANAGEMENT);
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return page.title();
    }
}
