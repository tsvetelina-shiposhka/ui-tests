@ui
Feature: Login functionality

  Background:
    Given user navigates to the Login page

  Scenario: user logs into Sauce labs
    When user enters valid username
    And user enters valid password
    And user clicks on the login button
    Then user should see page header value is 'Products'