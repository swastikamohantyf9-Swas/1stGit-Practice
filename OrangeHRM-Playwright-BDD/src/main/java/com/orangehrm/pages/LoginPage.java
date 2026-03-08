package com.orangehrm.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.orangehrm.utils.ConfigReader;

public class LoginPage {
    private Page page;

    // Locators
    private final String USERNAME_INPUT = "input[name='username']";
    private final String PASSWORD_INPUT = "input[name='password']";
    private final String LOGIN_BUTTON = "button[type='submit']";
    private final String ERROR_MESSAGE = ".oxd-alert-content";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void navigateToLoginPage() {
        page.navigate(ConfigReader.getBaseURL());
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    public void enterUsername(String username) {
        page.fill(USERNAME_INPUT, username);
    }

    public void enterPassword(String password) {
        page.fill(PASSWORD_INPUT, password);
    }

    public void clickLoginButton() {
        page.click(LOGIN_BUTTON);
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    public String getErrorMessage() {
        return page.textContent(ERROR_MESSAGE);
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return page.isVisible(ERROR_MESSAGE);
        } catch (Exception e) {
            return false;
        }
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
}
