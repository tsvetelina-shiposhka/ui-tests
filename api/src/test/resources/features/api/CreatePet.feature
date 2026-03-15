@api
Feature: Create Pet API Scenario

  Scenario: Pet is created and fetched
    When post request is executed via Create Pet endpoint
    Then the created pet is valid
    And user fetches the created pet by id
    And both pet objects should match
