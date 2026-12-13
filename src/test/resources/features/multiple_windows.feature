Feature: Multiple Windows Demo

  Scenario: Multiple Windows Test
    Given the main page is open
    When I navigate to the "Multiple Windows" page
    And I open a new window
    And I go to the new window
    Then The new window appears
