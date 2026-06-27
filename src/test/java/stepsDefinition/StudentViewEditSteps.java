package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.CreateNewStudentsPage;
import pageObject.StudentsDetailPage;

import java.util.Map;

public class StudentViewEditSteps {
    private final WebDriver driver;
    private final StudentsDetailPage detailPage;
    private final CreateNewStudentsPage createPage;

    public StudentViewEditSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.detailPage = new StudentsDetailPage(driver);
        this.createPage = new CreateNewStudentsPage(driver);
    }

    @When("I search for an existing student")
    public void i_search_for_an_existing_student() {
        String studentCode = CreateNewStudentsPage.getTargetStudentCode(driver);
        detailPage.findStudentByCode(studentCode);
    }

    @When("I click to view the student details")
    public void i_click_to_view_the_student_details() {
        detailPage.clickMenu3Dot();
        detailPage.clickXem();
    }

    @Then("the student details should match the saved data")
    public void the_student_details_should_match_the_saved_data() {
        Map<String, String> details = detailPage.verifyDataDisplayedAndReturnDetails();
        Assert.assertNotNull("Không thể lấy chi tiết học viên!", details);
    }

    @When("I click Edit student")
    public void i_click_edit_student() {
        driver.navigate().back();
        try { Thread.sleep(2000); } catch (Exception e) {}
        detailPage.clickMenu3Dot();
        detailPage.clickSua();
    }

    @When("I update the student fields with new valid data")
    public void i_update_the_student_fields_with_new_valid_data() {
        createPage.enterStudentInfo(
                "", "", "Updated Parent", "456 Avenue", "updated@test.com", "Nữ", "Mẹ", "",
                "Updated Student", "", "02/02/2012", "Nữ", "0911223344", "Updated desc", "School B", "Lớp 10", "Updated note", "Ngưng hoạt động",
                "Consultant B", "0988776655"
        );
    }

    @Then("the student should be updated successfully")
    public void the_student_should_be_updated_successfully() {
        boolean hasError = createPage.isErrorMessageDisplayed();
        Assert.assertFalse("Lỗi xuất hiện khi cập nhật học viên!", hasError);
    }
}
