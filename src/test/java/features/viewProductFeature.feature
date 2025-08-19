@Regression
Feature: View product details on product page
  Scenario Outline: View Specific Product
    Given Home page is visible successfully
    When User clicks on Signup-Login button
    Then Verify 'Login to your account' is visible
    And Enter correct "<email>" address and "<password>"
    When Click login button
    Then Verify that Logged in as "<name>" is visible
    Then Click on products button
    Then Click on view product button to view "<product-name>" details
    Then Verify product name as "<product-name>"
    Then Verify product category as "<category>"
    Then Verify product price as "<price>"
    Then Verify product availability as "<availability>"
    Then Verify product condition as "<condition>"
    Then Verify product Brand as "<Brand>"

    Examples:
      | name  | email           | password |  product-name  | category      | price | availability  | condition | Brand |
      | Omkar | omkar2@test.com | Test@123 |  Blue Top      | Women > Tops  | 500   | In Stock      | New       | Polo  |



