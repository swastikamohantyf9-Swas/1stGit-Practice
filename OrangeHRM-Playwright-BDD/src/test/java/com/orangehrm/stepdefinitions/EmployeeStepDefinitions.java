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
import com.orangehrm.pages.PIMPage;
import com.orangehrm.utils.DriverFactory;
import org.testng.Assert;

public class EmployeeStepDefinitions {
    private Page page;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private PIMPage pimPage;

    @Before
    public void setUp() {
        page = DriverFactory.initializeBrowser();
        loginPage = new LoginPage(page);
        dashboardPage = new DashboardPage(page);
        pimPage = new PIMPage(page);
    }

    @When("I navigate to PIM module")
    public void navigateToPIMModule() {
        dashboardPage.clickPIMMenu();
    }

    @Then("Employee list should be displayed")
    public void verifyEmployeeListDisplayed() {
        boolean isEmployeeListDisplayed = pimPage.isEmployeeListDisplayed();
        Assert.assertTrue(isEmployeeListDisplayed, "Employee list should be displayed");
    }

    @And("I should be able to search for employees")
    public void verifyEmployeeSearchFunctionality() {
        boolean isPIMPageDisplayed = pimPage.isPIMPageDisplayed();
        Assert.assertTrue(isPIMPageDisplayed, "PIM page should be displayed for employee search");
    }

    @After
    public void tearDown() {
        DriverFactory.closeBrowser();
    }
}
