Feature: Orange HRM Employee Management
  As an HR user
  I want to manage employee information
  So that I can maintain accurate employee records

  Scenario: Search and view employee record
    Given I navigate to Orange HRM login page
    When I enter username "Admin" and password "admin123"
    And I click the login button
    Then I should be logged in successfully
    When I navigate to PIM module
    Then Employee list should be displayed
    And I should be able to search for employees
