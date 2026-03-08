package com.orangehrm.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

public class PIMPage {
    private Page page;

    // Locators
    private final String PIM_HEADING = "h6:has-text('Employee')";
    private final String EMPLOYEE_LIST_TABLE = ".oxd-table";
    private final String SEARCH_INPUT = "input[placeholder='Type for hints...']";
    private final String SEARCH_BUTTON = "button:has-text('Search')";

    public PIMPage(Page page) {
        this.page = page;
    }

    public boolean isPIMPageDisplayed() {
        try {
            page.waitForSelector(EMPLOYEE_LIST_TABLE, new Page.WaitForSelectorOptions().setTimeout(10000));
            return page.isVisible(EMPLOYEE_LIST_TABLE);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEmployeeListDisplayed() {
        try {
            return page.isVisible(EMPLOYEE_LIST_TABLE);
        } catch (Exception e) {
            return false;
        }
    }

    public void searchEmployee(String employeeName) {
        page.fill(SEARCH_INPUT, employeeName);
        page.click(SEARCH_BUTTON);
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    public String getPageTitle() {
        return page.title();
    }
}
