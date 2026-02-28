@ui
Feature: Login functionality

  Background:
    Given the user navigates to the Login page

  Scenario: User logs into Sauce labs
    When the user enters valid username
    And the user enters valid password
    And the user clicks on the login button
    Then the user should see page header value is 'Products'