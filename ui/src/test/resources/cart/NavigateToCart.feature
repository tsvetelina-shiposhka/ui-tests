@ui
Feature: Navigate to shopping cart

  Background:
    Given user is logged in
    And user added a product to the shopping cart

  Scenario: navigate to shopping cart
    When user navigates to shopping cart page
    And user sees selected product
    And user clicks the Checkout button
    Then user should redirect to checkout step one page