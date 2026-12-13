Feature: Values
  As a user, I want the values to be faithful to reality

  Scenario: The values match
    Given the main page is open
    When I navigate to the "Sortable Data Tables" page
    Then The data is displayed
    And  The values match expected ones
