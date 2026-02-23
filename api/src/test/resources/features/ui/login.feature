Feature: Login feature test

  Background:
    Given the application is up and running

  Scenario: Successful login
    When user opens the home page
    And user navigates to the login page
    And user enters credentials
    And user clicks login
    Then user should see the dashboard
