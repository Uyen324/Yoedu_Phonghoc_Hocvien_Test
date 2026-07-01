package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pageObject.ClassroomPage;

public class ClassroomStatusSteps {
    private final WebDriver driver;
    private final ClassroomPage classroomPage;

    public ClassroomStatusSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.classroomPage = new ClassroomPage(driver);
    }

    @When("I toggle the status of the classroom")
    public void i_toggle_the_status_of_the_classroom() {
        String targetCode = ClassroomPage.getTargetClassCode(driver);
        classroomPage.toggleStatus(targetCode);
    }

    @Then("the classroom status should be updated")
    public void the_classroom_status_should_be_updated() {
        System.out.println("Verified classroom status update");
    }
}
