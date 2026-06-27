package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pageObject.ClassRoomDetailPage;
import pageObject.CreateNewClassRoomPage;

import java.util.Map;

public class ClassroomViewEditSteps {
    private WebDriver driver;
    private ClassRoomDetailPage detailPage;
    private CreateNewClassRoomPage createPage;

    public ClassroomViewEditSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.detailPage = new ClassRoomDetailPage(driver);
        this.createPage = new CreateNewClassRoomPage(driver);
    }

    @When("I search for an existing classroom")
    public void i_search_for_an_existing_classroom() {
        detailPage.findClassByCode(CreateNewClassRoomPage.getTargetClassCode(driver));
    }

    @When("I click to view the classroom details")
    public void i_click_to_view_the_classroom_details() {
        detailPage.clickMenu3Dot();
        detailPage.clickXem();
    }

    @Then("the classroom details should match the saved data")
    public void the_classroom_details_should_match_the_saved_data() {
        Map<String, String> details = detailPage.verifyDataDisplayedAndReturnDetails();
        // Just checking if data is pulled successfully. Assertions are inside the method.
    }

    @When("I click Edit classroom")
    public void i_click_edit_classroom() {
        detailPage.clickMenu3Dot();
        detailPage.clickSua();
    }

    @When("I update the classroom fields with new valid data")
    public void i_update_the_classroom_fields_with_new_valid_data() {
        createPage.enterClassroomInfo("", "Updated Room Name", "Updated Description", "40", "Thạch Lam", "Không hoạt động");
    }

    @Then("the classroom should be updated successfully")
    public void the_classroom_should_be_updated_successfully() {
        boolean hasError = createPage.isErrorMessageDisplayed();
        org.junit.Assert.assertFalse("Lỗi xuất hiện khi cập nhật phòng học!", hasError);
    }
}
