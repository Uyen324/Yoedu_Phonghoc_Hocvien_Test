package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pageObject.ClassroomPage;

public class ClassroomDeleteSteps {
    private final ContextSteps contextSteps;
    private final ClassroomPage classroomPage;

    public ClassroomDeleteSteps(ContextSteps contextSteps) {
        this.contextSteps = contextSteps;
        WebDriver driver = contextSteps.getDriver();
        this.classroomPage = new ClassroomPage(driver);
    }

    @When("I click Delete classroom")
    public void i_click_delete_classroom() {
        classroomPage.clickMenu3Dot();
        classroomPage.clickXoa();
    }

    @When("I confirm the deletion")
    public void i_confirm_the_deletion() {
        classroomPage.xacNhanXoa();
    }

    @When("I cancel the deletion")
    public void i_cancel_the_deletion() {
        classroomPage.clickDong();
    }

    @Then("the classroom should be deleted successfully")
    public void the_classroom_should_be_deleted_successfully() {
        String targetCode = (String) contextSteps.getContext("CLASS_CODE");
        if (targetCode == null) {
            targetCode = classroomPage.getTargetClassCode();
            contextSteps.setContext("CLASS_CODE", targetCode);
        }
        boolean exists = classroomPage.classroomExistsWithReload(targetCode, false);
        Assert.assertFalse(exists, "Phòng học '" + targetCode + "' vẫn tồn tại sau khi xóa!");
    }

    @Then("the classroom should still exist in the list")
    public void the_classroom_should_still_exist_in_the_list() {
        String targetCode = (String) contextSteps.getContext("CLASS_CODE");
        if (targetCode == null) {
            targetCode = classroomPage.getTargetClassCode();
            contextSteps.setContext("CLASS_CODE", targetCode);
        }
        boolean exists = classroomPage.classroomExistsWithReload(targetCode, true);
        Assert.assertTrue(exists, "Phòng học '" + targetCode + "' không tồn tại!");
    }
}
