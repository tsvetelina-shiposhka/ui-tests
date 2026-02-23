@ui
Feature: Checkout first step functionality

  Background:
    Given user is logged in
    And user added a product to the shopping cart
    And user navigates to shopping cart page
    And user clicks the Checkout button

  Scenario: user fill data in Checkout first step
    When user enters valid first name
    And user enters valid last name
    And user enters valid postal code
    And user clicks on the continue button
    Then user should see checkout page header Checkout: Overview