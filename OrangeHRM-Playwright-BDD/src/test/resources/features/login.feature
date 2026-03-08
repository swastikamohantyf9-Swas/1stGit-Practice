Feature: Orange HRM Login Functionality
  As a user
  I want to login to Orange HRM application
  So that I can access the employee management system

  Scenario: Successful Login with valid credentials
    Given I navigate to Orange HRM login page
    When I enter username "Admin" and password "admin123"
    And I click the login button
    Then I should be logged in successfully
    And Dashboard should be displayed

  Scenario: Failed Login with invalid credentials
    Given I navigate to Orange HRM login page
    When I enter username "Admin" and password "wrongpassword"
    And I click the login button
    Then I should see an error message "Invalid credentials"
