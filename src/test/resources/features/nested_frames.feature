Feature: Nested Frames Demo

  Scenario: Nested Frames Test
    Given the main page is open
    When I navigate to the "Frames" page
    And I navigate to the "Nested Frames" page
    Then The left frame says "LEFT"
    And The right frame says "RIGHT"
