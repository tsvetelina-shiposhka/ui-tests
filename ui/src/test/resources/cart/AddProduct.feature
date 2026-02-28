@ui
Feature: Add a product to the shopping cart

  Background:
    Given the user is logged in

  Scenario: User adds product in shopping cart
    When the user navigates to the Home page
    And the user clicks the Add to cart button for the Sauce Labs Fleece Jacket product
    Then the user should see a red notification number on the cart icon