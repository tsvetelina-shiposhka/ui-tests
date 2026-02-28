@ui
Feature: Checkout second step functionality

  Background:
    Given the user is logged in
    And the user added a product to the shopping cart
    And the user navigates to shopping cart page
    And the user clicks the Checkout button
    And the user enters valid first name
    And the user enters valid last name
    And the user enters valid postal code
    And the user clicks on the continue button

  Scenario: User finishes the order
    When the user sees chosen product in Checkout second step
    And the user clicks on the finish button
    Then the user should see "Thank you for your order!" page