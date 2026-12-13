Feature: Enable
  As a user, I want to be able to work with dynamic contols

  Scenario: Enable and write
    As a user, I want the text I write to keep as it is
    Given the main page is open
    When I navigate to the "Dynamic Controls" page
    And  I activate the field
    Then The field is enabled
    When I write a random text
    Then My text is displayed
