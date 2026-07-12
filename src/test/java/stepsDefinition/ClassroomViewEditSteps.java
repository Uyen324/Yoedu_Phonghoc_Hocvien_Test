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
    private final ContextSteps contextSteps;
    private final ClassroomPage classroomPage;

    // Fields to save state for assertion checks
    private String lastEnteredName;
    private String lastEnteredDescription;
    private String lastEnteredMaxStudents;
    private String lastEnteredFacility;
    private String lastEnteredStatus;

    public ClassroomViewEditSteps(ContextSteps contextSteps) {
        this.contextSteps = contextSteps;
        WebDriver driver = contextSteps.getDriver();
        this.classroomPage = new ClassroomPage(driver);
    }

    @When("I search for an existing classroom")
    public void i_search_for_an_existing_classroom() {
        String targetCode = (String) contextSteps.getContext("CLASS_CODE");
        if (targetCode == null) {
            targetCode = classroomPage.getTargetClassCode();
            contextSteps.setContext("CLASS_CODE", targetCode);
        }
        classroomPage.findClassByCode(targetCode);
    }

    @When("I click to view the classroom details")
    public void i_click_to_view_the_classroom_details() {
        classroomPage.clickMenu3Dot();
        classroomPage.clickXem();
    }

    @Then("the classroom details should match the saved data")
    public void the_classroom_details_should_match_the_saved_data() {
        Map<String, String> details = classroomPage.getClassroomDetails();
        Assert.assertNotNull(details, "Không thể lấy chi tiết phòng học!");
        Assert.assertFalse(details.get("code").isEmpty(), "Mã phòng học không được hiển thị!");
        Assert.assertFalse(details.get("name").isEmpty(), "Tên phòng học không được hiển thị!");
        Assert.assertFalse(details.get("facility").isEmpty(), "Cơ sở không được hiển thị!");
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

        classroomPage.enterClassroomInfo("__NO_CHANGE__", lastEnteredName, lastEnteredDescription, lastEnteredMaxStudents, lastEnteredFacility, lastEnteredStatus);
    }

    @Then("the classroom should be updated successfully and details match the updated data")
    public void the_classroom_should_be_updated_successfully_and_details_match_the_updated_data() {
        boolean hasError = classroomPage.isErrorMessageDisplayed();
        Assert.assertFalse(hasError, "Lỗi xuất hiện khi cập nhật phòng học!");

        classroomPage.waitForRedirectToList();

        String targetCode = (String) contextSteps.getContext("CLASS_CODE");
        if (targetCode == null) {
            targetCode = classroomPage.getTargetClassCode();
            contextSteps.setContext("CLASS_CODE", targetCode);
        }

        // Verify updated row in the table
        Map<String, String> rowData = classroomPage.getRowDataFromTable(targetCode);
        Assert.assertNotNull(rowData, "Không tìm thấy phòng học có mã: " + targetCode + " trong bảng!");
        Assert.assertEquals(rowData.get("name"), lastEnteredName, "Tên phòng học không khớp!");

        // Click Xem and verify exact details match
        classroomPage.searchAndGetResults(targetCode);
        classroomPage.findClassByCode(targetCode);
        classroomPage.clickMenu3Dot();
        classroomPage.clickXem();

        Map<String, String> details = classroomPage.getClassroomDetails();
        Assert.assertNotNull(details, "Không lấy được thông tin chi tiết phòng học!");
        Assert.assertEquals(details.get("code"), targetCode, "Mã phòng học không khớp!");
        Assert.assertEquals(details.get("name"), lastEnteredName, "Tên phòng học không khớp!");
        Assert.assertEquals(details.get("description"), lastEnteredDescription, "Diễn giải không khớp!");
        Assert.assertEquals(details.get("maxStudents"), lastEnteredMaxStudents, "Số lượng tối đa không khớp!");
        Assert.assertEquals(details.get("facility"), lastEnteredFacility, "Cơ sở không khớp!");
        Assert.assertEquals(details.get("status"), lastEnteredStatus, "Trạng thái không khớp!");

        classroomPage.clickBackButton();
    }
}
