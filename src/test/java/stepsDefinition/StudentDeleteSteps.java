package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pageObject.StudentPage;

public class StudentDeleteSteps {
    private final ContextSteps contextSteps;
    private final StudentPage studentPage;

    public StudentDeleteSteps(ContextSteps contextSteps) {
        this.contextSteps = contextSteps;
        WebDriver driver = contextSteps.getDriver();
        this.studentPage = new StudentPage(driver);
    }

    @When("I click Delete student")
    public void i_click_delete_student() {
        studentPage.clickMenu3Dot();
        studentPage.clickXoa();
    }

    @Then("the student should be deleted successfully")
    public void the_student_should_be_deleted_successfully() {
        String studentCode = (String) contextSteps.getContext("STUDENT_CODE");
        if (studentCode == null) {
            studentCode = studentPage.getTargetStudentCode();
            contextSteps.setContext("STUDENT_CODE", studentCode);
        }
        boolean exists = studentPage.studentExistsWithReload(studentCode, false);
        Assert.assertFalse(exists, "Học viên '" + studentCode + "' vẫn tồn tại sau khi xóa!");
    }
}
