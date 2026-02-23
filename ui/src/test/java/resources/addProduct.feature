@ui
Feature: Add a product to the shopping cart

  Background:
    Given user is logged in

  Scenario: user adds product in shopping cart
    When user navigates to the Home page
    And user clicks the Add to cart button for the Sauce Labs Fleece Jacket product
    Then user should see a red notification number on the cart icon