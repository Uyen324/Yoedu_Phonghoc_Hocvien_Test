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
    private final ContextSteps contextSteps;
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
        this.contextSteps = contextSteps;
        WebDriver driver = contextSteps.getDriver();
        this.studentPage = new StudentPage(driver);
    }

    @When("I search for an existing student")
    public void i_search_for_an_existing_student() {
        String studentCode = (String) contextSteps.getContext("STUDENT_CODE");
        if (studentCode == null) {
            studentCode = studentPage.getTargetStudentCode();
            contextSteps.setContext("STUDENT_CODE", studentCode);
        }
        studentPage.findStudentByCode(studentCode);
    }

    @When("I click to view the student details")
    public void i_click_to_view_the_student_details() {
        studentPage.clickMenu3Dot();
        studentPage.clickXem();
    }

    @Then("the student details should match the saved data")
    public void the_student_details_should_match_the_saved_data() {
        Map<String, String> details = studentPage.getStudentDetails();
        Assert.assertNotNull(details, "Không thể lấy chi tiết học viên!");
        Assert.assertFalse(details.get("code").isEmpty(), "Mã học sinh không được hiển thị!");
        Assert.assertFalse(details.get("parentName").isEmpty(), "Tên phụ huynh không được hiển thị!");
        Assert.assertFalse(details.get("parentPhone").isEmpty(), "SĐT phụ huynh không được hiển thị!");
        Assert.assertFalse(details.get("name").isEmpty(), "Tên học sinh không được hiển thị!");
        studentPage.clickBackButton();
    }

    @When("I click Edit student")
    public void i_click_edit_student() {
        studentPage.goBack();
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
                lastStudentName, "__NO_CHANGE__", lastBirthday, lastStudentGender, lastStudentPhone,
                lastDescription, lastCurrentSchool, lastGrade, lastNote, lastStatus,
                lastConsultant, lastReferrerPhone
        );
    }

    @Then("the student should be updated successfully and details match the updated data")
    public void the_student_should_be_updated_successfully_and_details_match_the_updated_data() {
        boolean hasError = studentPage.isErrorMessageDisplayed();
        Assert.assertFalse(hasError, "Lỗi xuất hiện khi cập nhật học viên!");

        studentPage.waitForRedirectToList();

        String targetCode = (String) contextSteps.getContext("STUDENT_CODE");
        if (targetCode == null) {
            targetCode = studentPage.getTargetStudentCode();
            contextSteps.setContext("STUDENT_CODE", targetCode);
        }

        // Verify updated student row in list table
        Map<String, String> rowData = studentPage.getRowDataFromTable(targetCode);
        Assert.assertNotNull(rowData, "Không tìm thấy học viên có mã: " + targetCode + " trên bảng!");
        Assert.assertEquals(rowData.get("name"), lastStudentName, "Tên học viên không khớp trên bảng!");
        Assert.assertEquals(rowData.get("parentName"), lastParentName, "Tên phụ huynh không khớp trên bảng!");

        // Click Xem and verify details match
        studentPage.searchAndGetResults(targetCode);
        studentPage.findStudentByCode(targetCode);
        studentPage.clickMenu3Dot();
        studentPage.clickXem();

        Map<String, String> details = studentPage.getStudentDetails();
        Assert.assertNotNull(details, "Không lấy được thông tin chi tiết học viên!");
        Assert.assertEquals(details.get("code"), targetCode, "Mã học viên chi tiết không khớp!");
        Assert.assertEquals(details.get("name"), lastStudentName, "Tên học sinh chi tiết không khớp!");
        Assert.assertEquals(details.get("parentName"), lastParentName, "Tên phụ huynh chi tiết không khớp!");
        Assert.assertEquals(details.get("parentGender"), lastParentGender, "Giới tính phụ huynh chi tiết không khớp!");

        studentPage.clickBackButton();
    }
}
