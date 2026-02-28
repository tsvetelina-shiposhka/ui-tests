@ui
Feature: Navigate to shopping cart

  Background:
    Given the user is logged in
    And the user added a product to the shopping cart

  Scenario: User navigates to shopping cart
    When the user navigates to shopping cart page
    And the user sees selected product
    And the user clicks the Checkout button
    Then the user should redirect to checkout step one page