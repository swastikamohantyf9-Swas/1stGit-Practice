package com.orangehrm.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import com.microsoft.playwright.Page;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.utils.DriverFactory;
import org.testng.Assert;

public class LoginStepDefinitions {
    private Page page;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Before
    public void setUp() {
        page = DriverFactory.initializeBrowser();
        loginPage = new LoginPage(page);
        dashboardPage = new DashboardPage(page);
    }

    @Given("I navigate to Orange HRM login page")
    public void navigateToLoginPage() {
        loginPage.navigateToLoginPage();
    }

    @When("I enter username {string} and password {string}")
    public void enterCredentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @And("I click the login button")
    public void clickLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("I should be logged in successfully")
    public void verifyLoginSuccess() {
        boolean isLoggedIn = dashboardPage.isUserLoggedIn();
        Assert.assertTrue(isLoggedIn, "User should be logged in successfully");
    }

    @And("Dashboard should be displayed")
    public void verifyDashboardDisplayed() {
        boolean isDashboardDisplayed = dashboardPage.isDashboardDisplayed();
        Assert.assertTrue(isDashboardDisplayed, "Dashboard should be displayed");
    }

    @Then("I should see an error message {string}")
    public void verifyErrorMessage(String expectedMessage) {
        boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed();
        Assert.assertTrue(isErrorDisplayed, "Error message should be displayed");
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertNotNull(actualMessage, "Error message should not be null");
    }

    @After
    public void tearDown() {
        DriverFactory.closeBrowser();
    }
}
