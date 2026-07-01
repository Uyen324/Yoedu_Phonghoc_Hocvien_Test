Feature: Management Class Room
  As a YoEdu administrator
  I want to manage classrooms
  So that I can create, view, edit, delete, and search classrooms

  Background:
    Given I log in as administrator

  # A. Create Classroom
  Scenario: Create a new classroom with all valid information
    When I navigate to the classroom management page
    And I click on Create Classroom button
    And I enter valid classroom data:
      | Name           | Description      | MaxStudents | Facility  | Status    |
      | Room Auto Test | Description Auto | 30          | Thạch Lam | Hoạt động |
    And I click Save classroom
    Then the new classroom should be created successfully and details match the input data

  Scenario: Create a new classroom with missing optional information
    When I navigate to the classroom management page
    And I click on Create Classroom button
    And I enter valid classroom data:
      | Name               | Description | MaxStudents | Facility  | Status |
      | Room Required Only |             |             | Thạch Lam |        |
    And I click Save classroom
    Then the new classroom should be created successfully and details match the input data

  Scenario: Attempt to create classroom without required fields
    When I navigate to the classroom management page
    And I click on Create Classroom button
    And I enter empty classroom data
    And I click Save classroom
    Then I should see validation errors for required classroom fields

  Scenario: Attempt to create classroom with duplicate code
    When I navigate to the classroom management page
    And I click on Create Classroom button
    And I enter classroom data with an existing code:
      | Code               | Name                |
      | PHONG_AUTO_DUP_001 | Duplicate Test Room |
    And I click Save classroom
    Then I should see a validation error for duplicate classroom code

  # B. View Classroom
  Scenario: View classroom details
    When I navigate to the classroom management page
    And I search for an existing classroom
    And I click to view the classroom details
    Then the classroom details should match the saved data

  # C. Edit Classroom
  Scenario: Edit an existing classroom with valid data
    When I navigate to the classroom management page
    And I search for an existing classroom
    And I click Edit classroom
    And I update the classroom fields with new valid data:
      | Name              | Description         | MaxStudents | Facility  | Status          |
      | Updated Room Name | Updated Description | 40          | Thạch Lam | Không hoạt động |
    And I click Save classroom
    Then the classroom should be updated successfully and details match the updated data

  # D. Delete Classroom
  Scenario: Delete an existing classroom successfully
    When I navigate to the classroom management page
    And I search for an existing classroom
    And I click Delete classroom
    And I confirm the deletion
    Then the classroom should be deleted successfully

  Scenario: Cancel classroom deletion
    When I navigate to the classroom management page
    And I search for an existing classroom
    And I click Delete classroom
    And I cancel the deletion
    Then the classroom should still exist in the list

  # E. Search Classroom
  Scenario Outline: Search classroom by valid criteria
    When I navigate to the classroom management page
    And I search classroom by "<Criteria>" with value "<Value>"
    Then the classroom search results should contain "<Value>"

    Examples:
      | Criteria    | Value          |
      | Code        | PHONG_AUTO_    |
      | Name        | Room Auto      |

  Scenario: Search classroom by invalid keyword
    When I navigate to the classroom management page
    And I search classroom with invalid keyword "INVALID_ROOM_XYZ_123"
    Then the classroom search results should be empty
