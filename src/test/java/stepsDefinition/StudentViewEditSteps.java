package stepsDefinition;

import common.ContextSteps;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.StudentPage;

import java.util.List;
import java.util.Map;

public class StudentViewEditSteps {
    private final WebDriver driver;
    private final StudentPage studentPage;

    // Fields to save state for assertion checks
    private String lastParentName;
    private String lastParentAddress;
    private String lastParentEmail;
    private String lastParentGender;
    private String lastRelationship;
    private String lastStudentName;
    private String lastBirthday;
    private String lastStudentGender;
    private String lastStudentPhone;
    private String lastDescription;
    private String lastCurrentSchool;
    private String lastGrade;
    private String lastNote;
    private String lastStatus;
    private String lastConsultant;
    private String lastReferrerPhone;

    public StudentViewEditSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.studentPage = new StudentPage(driver);
    }

    @When("I search for an existing student")
    public void i_search_for_an_existing_student() {
        String studentCode = StudentPage.getTargetStudentCode(driver);
        studentPage.findStudentByCode(studentCode);
    }

    @When("I click to view the student details")
    public void i_click_to_view_the_student_details() {
        studentPage.clickMenu3Dot();
        studentPage.clickXem();
    }

    @Then("the student details should match the saved data")
    public void the_student_details_should_match_the_saved_data() {
        Map<String, String> details = studentPage.verifyDataDisplayedAndReturnDetails();
        Assert.assertNotNull(details, "Không thể lấy chi tiết học viên!");
        studentPage.clickBackButton();
    }

    @When("I click Edit student")
    public void i_click_edit_student() {
        driver.navigate().back();
        try { Thread.sleep(2000); } catch (Exception e) {}
        studentPage.clickMenu3Dot();
        studentPage.clickSua();
    }

    @When("I update the student fields with new valid data:")
    public void i_update_the_student_fields_with_new_valid_data(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        Map<String, String> row = data.get(0);

        this.lastParentName = row.get("ParentName");
        this.lastParentAddress = row.get("ParentAddress");
        this.lastParentEmail = row.get("ParentEmail");
        this.lastParentGender = row.get("ParentGender");
        this.lastRelationship = row.get("Relationship");
        this.lastStudentName = row.get("StudentName");
        this.lastBirthday = row.get("Birthday");
        this.lastStudentGender = row.get("StudentGender");
        this.lastStudentPhone = row.get("StudentPhone");
        this.lastDescription = row.get("Description");
        this.lastCurrentSchool = row.get("CurrentSchool");
        this.lastGrade = row.get("Grade");
        this.lastNote = row.get("Note");
        this.lastStatus = row.get("Status");
        this.lastConsultant = row.get("Consultant");
        this.lastReferrerPhone = row.get("ReferrerPhone");

        studentPage.enterStudentInfo(
                "", "", lastParentName, lastParentAddress, lastParentEmail, lastParentGender, lastRelationship, "",
                lastStudentName, "", lastBirthday, lastStudentGender, lastStudentPhone,
                lastDescription, lastCurrentSchool, lastGrade, lastNote, lastStatus,
                lastConsultant, lastReferrerPhone
        );
    }

    @Then("the student should be updated successfully and details match the updated data")
    public void the_student_should_be_updated_successfully_and_details_match_the_updated_data() {
        boolean hasError = studentPage.isErrorMessageDisplayed();
        Assert.assertFalse(hasError, "Lỗi xuất hiện khi cập nhật học viên!");

        // Return to the list page
        studentPage.clickBackButton();

        String targetCode = StudentPage.getTargetStudentCode(driver);

        // Verify updated student row in list table
        studentPage.verifyStudentInTable(targetCode, lastStudentName, lastParentName);

        // Click Xem and verify details match
        studentPage.verifyStudentDetails(targetCode, lastStudentName, lastParentName, lastParentGender);
    }
}
