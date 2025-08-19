@Regression
Feature: Login into account
  Scenario Outline: Login user to the application with valid creds
  Given Home page is visible successfully
  When User clicks on Signup-Login button
  Then Verify 'Login to your account' is visible
  And Enter correct "<email>" address and "<password>"
  When Click login button
  Then Verify that Logged in as "<name>" is visible

Examples:
| name  | email           | password |
| Omkar | omkar2@test.com | Test@123 |

  Scenario Outline: Login user to the application with invalid creds
    Given Home page is visible successfully
    When User clicks on Signup-Login button
    Then Verify 'Login to your account' is visible
    And Enter correct "<email>" address and "<password>"
    When Click login button
    Then Verify that 'Your email or password is incorrect!' message is visible


    Examples:
      | name  | email           | password |
      | Omkar | omkar2@test.com | Test@124 |

