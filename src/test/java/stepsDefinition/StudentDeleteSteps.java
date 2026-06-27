package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pageObject.DeleteStudentsPage;
import pageObject.VerifyStudentsPage;
import pageObject.CreateNewStudentsPage;

public class StudentDeleteSteps {
    private WebDriver driver;
    private DeleteStudentsPage deletePage;
    private VerifyStudentsPage verifyPage;

    public StudentDeleteSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.deletePage = new DeleteStudentsPage(driver);
        this.verifyPage = new VerifyStudentsPage(driver);
    }

    @When("I click Delete student")
    public void i_click_delete_student() {
        deletePage.clickMenu3Dot();
        deletePage.clickXoa();
    }

    @Then("the student should be deleted successfully")
    public void the_student_should_be_deleted_successfully() {
        String studentCode = CreateNewStudentsPage.getTargetStudentCode(driver);
        verifyPage.verifyStudentWithReload(studentCode, false);
    }
}
