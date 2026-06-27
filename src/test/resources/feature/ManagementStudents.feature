Feature: Management Students
  As a YoEdu administrator
  I want to manage students
  So that I can create, view, edit, delete, and search students

  Background:
    Given I log in as administrator
  # A. Create Student

  Scenario: Create a new student with all valid information
    When I navigate to the student management page
    And I click on Create Student button
    And I enter valid student data with all fields
    And I upload a valid image
    And I click Save student
    Then the new student should be created successfully

  Scenario: Attempt to create student without required fields
    When I navigate to the student management page
    And I click on Create Student button
    And I leave required student fields blank
    And I click Save student
    Then I should see validation errors for required student fields

  Scenario: Attempt to create student with duplicate phone number
    When I navigate to the student management page
    And I click on Create Student button
    And I enter student data with an existing phone number
    And I click Save student
    Then I should see a validation error for duplicate phone number
  # B. View Student

  Scenario: View student details
    When I navigate to the student management page
    And I search for an existing student
    And I click to view the student details
    Then the student details should match the saved data
  # C. Edit Student

  Scenario: Edit an existing student with valid data
    When I navigate to the student management page
    And I search for an existing student
    And I click to view the student details
    And I click Edit student
    And I update the student fields with new valid data
    And I click Save student
    Then the student should be updated successfully
  # D. Delete Student

  Scenario: Delete an existing student successfully
    When I navigate to the student management page
    And I search for an existing student
    And I click Delete student
    And I confirm the deletion
    Then the student should be deleted successfully
  # E. Basic Search

  Scenario Outline: Basic search student by valid criteria
    When I navigate to the student management page
    And I basic search student by "<Criteria>" with value "<Value>"
    Then the student search results should contain "<Value>"

    Examples:
      | Criteria | Value    |
      | Name     | Student  |
  # F. Advanced Search

  Scenario: Advanced search student by combined fields
    When I navigate to the student management page
    And I open advanced search for student
    And I fill in multiple advanced search criteria
    And I click Search in advanced search
    Then the advanced student search results should match the criteria
  # G. Reload List

  Scenario: Reload student list
    When I navigate to the student management page
    And I click Reload student list
    Then the student list should be refreshed
  # H. Export Excel

  Scenario: Export student list to Excel
    When I navigate to the student management page
    And I click Export Excel student list
    Then an Excel file should be downloaded successfully
