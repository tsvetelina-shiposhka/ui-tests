@ui
Feature: Checkout first step functionality

  Background:
    Given the user is logged in
    And the user added a product to the shopping cart
    And the user navigates to shopping cart page
    And the user clicks the Checkout button

  Scenario: User fills data in Checkout first step
    When the user enters valid first name
    And the user enters valid last name
    And the user enters valid postal code
    And the user clicks on the continue button
    Then the user should see checkout page header "Checkout: Overview"