Feature: AlertHandling
  As a user I want to handle alerts

  Scenario: I can accept an alert
    As a user I wanna accept alerts
    Given the main page is open
    When I navigate to the "JavaScript Alerts" page
    And I make the alert appear
    And I accept the alert
    Then The success message appears
