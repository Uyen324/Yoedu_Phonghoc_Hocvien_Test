package stepsDefinition;

import common.ContextSteps;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pageObject.ClassroomPage;

import java.util.List;
import java.util.Map;

public class ClassroomViewEditSteps {
    private final WebDriver driver;
    private final ClassroomPage classroomPage;

    // Fields to save state for assertion checks
    private String lastEnteredName;
    private String lastEnteredDescription;
    private String lastEnteredMaxStudents;
    private String lastEnteredFacility;
    private String lastEnteredStatus;

    public ClassroomViewEditSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.classroomPage = new ClassroomPage(driver);
    }

    @When("I search for an existing classroom")
    public void i_search_for_an_existing_classroom() {
        classroomPage.findClassByCode(ClassroomPage.getTargetClassCode(driver));
    }

    @When("I click to view the classroom details")
    public void i_click_to_view_the_classroom_details() {
        classroomPage.clickMenu3Dot();
        classroomPage.clickXem();
    }

    @Then("the classroom details should match the saved data")
    public void the_classroom_details_should_match_the_saved_data() {
        Map<String, String> details = classroomPage.verifyDataDisplayedAndReturnDetails();
        Assert.assertNotNull(details, "Không thể lấy chi tiết phòng học!");
        classroomPage.clickBackButton();
    }

    @When("I click Edit classroom")
    public void i_click_edit_classroom() {
        classroomPage.clickMenu3Dot();
        classroomPage.clickSua();
    }

    @When("I update the classroom fields with new valid data:")
    public void i_update_the_classroom_fields_with_new_valid_data(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        Map<String, String> row = data.get(0);

        this.lastEnteredName = row.get("Name");
        this.lastEnteredDescription = row.get("Description");
        this.lastEnteredMaxStudents = row.get("MaxStudents");
        this.lastEnteredFacility = row.get("Facility");
        this.lastEnteredStatus = row.get("Status");

        classroomPage.enterClassroomInfo("", lastEnteredName, lastEnteredDescription, lastEnteredMaxStudents, lastEnteredFacility, lastEnteredStatus);
    }

    @Then("the classroom should be updated successfully and details match the updated data")
    public void the_classroom_should_be_updated_successfully_and_details_match_the_updated_data() {
        boolean hasError = classroomPage.isErrorMessageDisplayed();
        Assert.assertFalse(hasError, "Lỗi xuất hiện khi cập nhật phòng học!");

        // Return to list page
        classroomPage.clickBackButton();

        String targetCode = ClassroomPage.getTargetClassCode(driver);

        // Verify updated row in the table
        classroomPage.verifyClassroomInTable(targetCode, lastEnteredName, lastEnteredFacility, lastEnteredStatus);

        // Click Xem and verify exact details match
        classroomPage.verifyClassroomDetails(
                targetCode,
                lastEnteredName,
                lastEnteredDescription,
                lastEnteredMaxStudents,
                lastEnteredFacility,
                lastEnteredStatus
        );
    }
}
