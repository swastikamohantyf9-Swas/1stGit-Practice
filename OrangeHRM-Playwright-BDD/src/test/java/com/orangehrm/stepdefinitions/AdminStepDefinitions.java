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
import com.orangehrm.pages.AdminPage;
import com.orangehrm.utils.DriverFactory;
import org.testng.Assert;

public class AdminStepDefinitions {
    private Page page;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private AdminPage adminPage;

    @Before
    public void setUp() {
        page = DriverFactory.initializeBrowser();
        loginPage = new LoginPage(page);
        dashboardPage = new DashboardPage(page);
        adminPage = new AdminPage(page);
    }

    @When("I click on the Admin menu")
    public void clickAdminMenu() {
        dashboardPage.clickAdminMenu();
    }

    @Then("Admin dashboard should be displayed")
    public void verifyAdminPageDisplayed() {
        boolean isAdminDisplayed = adminPage.isAdminPageDisplayed();
        Assert.assertTrue(isAdminDisplayed, "Admin page should be displayed");
    }

    @And("I should be able to see the user management section")
    public void verifyUserManagementSection() {
        boolean isUserManagementVisible = adminPage.isUserManagementSectionVisible();
        Assert.assertTrue(isUserManagementVisible, "User management section should be visible");
    }

    @After
    public void tearDown() {
        DriverFactory.closeBrowser();
    }
}
