@ui
Feature: End to End Order Flow

  Scenario: User completes a full order
    Given the user navigates to the Login page
    When the user enters valid username
    And the user enters valid password
    And the user clicks on the login button
    Then the user should see page header value is "Products"

    And the user navigates to the Home page
    And the user clicks the Add to cart button for the Sauce Labs Fleece Jacket product
    And the user should see a red notification number on the cart icon

    And the user navigates to shopping cart page
    And the user sees selected product
    And the user clicks the Checkout button
    Then the user should redirect to checkout step one page

    When the user enters valid first name
    And the user enters valid last name
    And the user enters valid postal code
    And the user clicks on the continue button
    Then the user should see checkout page header "Checkout: Overview"

    When the user sees chosen product in Checkout second step
    And the user clicks on the finish button
    Then the user should see "Thank you for your order!" page