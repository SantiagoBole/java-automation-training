Feature: File Download
  As a user I want to be abe to download a file

  Scenario: File download
    Given the main page is open
    When I navigate to the "File Download" page
    Then The file is displayed
    When I download the file
    Then The file is correctly downloaded
