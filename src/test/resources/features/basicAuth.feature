Feature: Basic Auth
  As a user I want to log in with basic auth

  Scenario: I can pass the basic auth
    Given I have the basic auth credentials
    And the main page is open
    When I navigate to the "Basic Auth" page
    Then The congratulations message appears
