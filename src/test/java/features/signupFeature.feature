@Regression
Feature: Create new account
  Scenario Outline: Register user to the application
    Given Home page is visible successfully
    When User clicks on Signup-Login button
    Then 'New User Signup!' is visible
    When User enters "<name>" and "<email>" address
    And Clicks Signup button
    When User selects title
    And Enters "<password>"
    And Selects "<dateofbirth>"
    And Enters "<first-name>", "<last-name>", and "<company>"
    And Enters "<address>", "<state>", "<city>", "<zipcode>", and "<mobile-number>"
    When User clicks on create account
    Then Verify that account is created successfully

    Examples:
      | name   | email            | password | dateofbirth  | first-name | last-name | company | address         | state  | city     | zipcode | mobile-number |
      | Omkar  | omkar5@test.com  | Test@123 | 7-March-2019 | Omkar      | Patil     | VOIS    | 123 Main Street | MH     | Kolhapur | 416003  | 9876543210    |




