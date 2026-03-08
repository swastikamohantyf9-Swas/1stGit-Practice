Feature: Orange HRM Admin Module
  As an admin user
  I want to manage the system functionality
  So that I can configure the application settings

  Scenario: Navigate to Admin module and view user list
    Given I navigate to Orange HRM login page
    When I enter username "Admin" and password "admin123"
    And I click the login button
    Then I should be logged in successfully
    When I click on the Admin menu
    Then Admin dashboard should be displayed
    And I should be able to see the user management section
