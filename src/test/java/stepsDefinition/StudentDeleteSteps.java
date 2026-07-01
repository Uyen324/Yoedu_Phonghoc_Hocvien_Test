package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pageObject.StudentPage;

public class StudentDeleteSteps {
    private final WebDriver driver;
    private final StudentPage studentPage;

    public StudentDeleteSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.studentPage = new StudentPage(driver);
    }

    @When("I click Delete student")
    public void i_click_delete_student() {
        studentPage.clickMenu3Dot();
        studentPage.clickXoa();
    }

    @Then("the student should be deleted successfully")
    public void the_student_should_be_deleted_successfully() {
        String studentCode = StudentPage.getTargetStudentCode(driver);
        studentPage.verifyStudentWithReload(studentCode, false);
    }
}
