Feature: Upload
  As a user, I want to upload a file

  Scenario: Upload a file
    Given the main page is open
    When I navigate to the "File Upload" page
    And I upload the file
    Then The file name is correct
