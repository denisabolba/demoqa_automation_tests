Feature: Test functionality of DemoQA

  Scenario: The user clicks a button and verifies the outcome
    Given user navigates to the DemoQA buttons page
    When he clicks the "Double Click Me" button
    Then  the message with text "You have done a double click" should appear

  Scenario: The user selects a term from the dropdown list and verifies it is selected
    Given the user navigates to the DemoQA dropdown page
    When he selects the option "Blue"
    Then the selected option should be "Blue"

  Scenario: Upload a file and verify the upload
    Given user navigates to the DemoQA upload page
    When he uploads the file "test-file.txt"
    Then the file "test-file.txt" should be uploaded successfully

  Scenario: Select a new date from the date picker and verify it is selected
    Given the user navigates to the DemoQA date picker page
    When he selects the date "02/28/2025"
    Then the selected date should be "02/28/2025"
