@ui
Feature: Checkout second step functionality

  Background:
    Given user is logged in
    And user added a product to the shopping cart
    And user navigates to shopping cart page
    And user clicks the Checkout button
    And user enters valid first name
    And user enters valid last name
    And user enters valid postal code
    And user clicks on the continue button

  Scenario: user finished the order
    When user sees chosen product in Checkout second step
    And user clicks on the finish button
    Then user should see thank you page