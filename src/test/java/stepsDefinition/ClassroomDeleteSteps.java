package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pageObject.DeleteClassRoomPage;
import pageObject.SearchClassRoomPage;
import pageObject.VerifyClassRoomPage;
import pageObject.CreateNewClassRoomPage;

public class ClassroomDeleteSteps {
    private WebDriver driver;
    private DeleteClassRoomPage deletePage;
    private VerifyClassRoomPage verifyPage;

    public ClassroomDeleteSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.deletePage = new DeleteClassRoomPage(driver);
        this.verifyPage = new VerifyClassRoomPage(driver);
    }

    @When("I click Delete classroom")
    public void i_click_delete_classroom() {
        deletePage.clickMenu3Dot();
        deletePage.clickXoa();
    }

    @When("I confirm the deletion")
    public void i_confirm_the_deletion() {
        deletePage.xacNhanXoa();
    }

    @When("I cancel the deletion")
    public void i_cancel_the_deletion() {
        deletePage.clickDong();
    }

    @Then("the classroom should be deleted successfully")
    public void the_classroom_should_be_deleted_successfully() {
        verifyPage.verifyClassroomWithReload(CreateNewClassRoomPage.getTargetClassCode(driver), false);
    }

    @Then("the classroom should still exist in the list")
    public void the_classroom_should_still_exist_in_the_list() {
        verifyPage.verifyClassroomWithReload(CreateNewClassRoomPage.getTargetClassCode(driver), true);
    }
}
