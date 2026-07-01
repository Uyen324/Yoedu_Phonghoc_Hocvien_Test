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
    And I enter valid student data:
      | ParentPassword | ParentName  | ParentAddress | ParentEmail     | ParentGender | Relationship | StudentName  | Birthday   | StudentGender | Description | CurrentSchool | Grade  | Note      | Status    | Consultant   | ReferrerPhone |
      | pass123        | Parent Auto | 123 Street    | parent@test.com | Nam          | Cha          | Student Auto | 01/01/2010 | Nam           | Test desc   | School A      | Lớp 10 | Note auto | Hoạt động | Consultant A | 0912345678    |
    And I upload a valid image
    And I click Save student
    Then the new student should be created successfully and details match the input data

  Scenario: Attempt to create student without required fields
    When I navigate to the student management page
    And I click on Create Student button
    And I enter empty student data
    And I click Save student
    Then I should see validation errors for required student fields

  Scenario: Attempt to create student with duplicate phone number
    When I navigate to the student management page
    And I click on Create Student button
    And I enter student data with an existing phone number:
      | ParentPhone | ParentPassword | ParentName | StudentName | Birthday   | StudentGender |
      | 0911223344  | pass123        | Parent Dup | Student Dup | 01/01/2010 | Nữ            |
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
    And I update the student fields with new valid data:
      | ParentName     | ParentAddress | ParentEmail      | ParentGender | Relationship | StudentName     | Birthday   | StudentGender | StudentPhone | Description  | CurrentSchool | Grade  | Note         | Status          | Consultant   | ReferrerPhone |
      | Updated Parent | 456 Avenue    | updated@test.com | Nữ           | Mẹ           | Updated Student | 02/02/2012 | Nữ            | 0911223344   | Updated desc | School B      | Lớp 10 | Updated note | Ngưng hoạt động | Consultant B | 0988776655    |
    And I click Save student
    Then the student should be updated successfully and details match the updated data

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
