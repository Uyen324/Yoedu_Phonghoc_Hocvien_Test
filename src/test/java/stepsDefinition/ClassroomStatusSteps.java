package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pageObject.ClassroomPage;

public class ClassroomStatusSteps {
    private final ContextSteps contextSteps;
    private final ClassroomPage classroomPage;
    private boolean initialStatus;
    private String targetCode;

    public ClassroomStatusSteps(ContextSteps contextSteps) {
        this.contextSteps = contextSteps;
        WebDriver driver = contextSteps.getDriver();
        this.classroomPage = new ClassroomPage(driver);
    }

    @When("I toggle the status of the classroom")
    public void i_toggle_the_status_of_the_classroom() {
        targetCode = (String) contextSteps.getContext("CLASS_CODE");
        if (targetCode == null) {
            targetCode = classroomPage.getTargetClassCode();
            contextSteps.setContext("CLASS_CODE", targetCode);
        }
        initialStatus = classroomPage.isClassroomStatusChecked(targetCode);
        classroomPage.toggleStatus(targetCode);
    }

    @Then("the classroom status should be updated")
    public void the_classroom_status_should_be_updated() {
        boolean currentStatus = classroomPage.isClassroomStatusChecked(targetCode);
        Assert.assertNotEquals(currentStatus, initialStatus, "Trạng thái phòng học chưa được cập nhật thành công!");
    }
}
