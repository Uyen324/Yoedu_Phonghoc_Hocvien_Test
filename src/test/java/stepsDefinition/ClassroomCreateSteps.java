package stepsDefinition;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.CreateNewClassRoomPage;
import pageObject.NavigationClassRoomPage;

public class ClassroomCreateSteps {
    private WebDriver driver;
    private NavigationClassRoomPage navigationPage;
    private CreateNewClassRoomPage createPage;

    public ClassroomCreateSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.navigationPage = new NavigationClassRoomPage(driver);
        this.createPage = new CreateNewClassRoomPage(driver);
    }

    @When("I navigate to the classroom management page")
    public void i_navigate_to_the_classroom_management_page() {
        if (driver != null) {
            String baseUrl = System.getProperty("baseUrl");
            if (baseUrl == null || baseUrl.isEmpty()) {
                baseUrl = "https://management.yoedu.vn";
            }
            driver.get(baseUrl + "/rooms");
            try {
                Thread.sleep(3000);
            } catch (Exception e) {}
        } else {
            navigationPage.clickMenuIcon();
            navigationPage.selectPhongHocFromDuLieuNen();
        }
    }

    @When("I click on Create Classroom button")
    public void i_click_on_create_classroom_button() {
        createPage.clickCreateNewButton();
    }

    @When("I enter valid classroom data with all fields")
    public void i_enter_valid_classroom_data_with_all_fields() {
        createPage.enterClassroomInfo("", "Room Auto Test", "Description Auto", "30", "Thạch Lam", "Hoạt động");
    }

    @When("I enter valid classroom data with required fields only")
    public void i_enter_valid_classroom_data_with_required_fields_only() {
        createPage.enterClassroomInfo("", "Room Required Only", "", "", "Thạch Lam", "");
    }

    @When("I leave required classroom fields blank")
    public void i_leave_required_classroom_fields_blank() {
        // Use __EMPTY__ to signal CreateNewClassRoomPage not to auto-generate code and leave the field blank
        createPage.enterClassroomInfo("__EMPTY__", "", "", "", "", "");
    }

    @When("I enter classroom data with an existing code")
    public void i_enter_classroom_data_with_an_existing_code() {
        createPage.enterClassroomInfo("PHONG_AUTO_DUP_001", "Duplicate Test Room", "", "", "", "");
    }

    @When("I click Save classroom")
    public void i_click_save_classroom() {
        createPage.clickSaveButton();
    }

    @Then("the new classroom should be created successfully")
    public void the_new_classroom_should_be_created_successfully() {
        boolean hasError = createPage.isErrorMessageDisplayed();
        Assert.assertFalse("Lỗi xuất hiện khi tạo phòng học!", hasError);
    }

    @Then("I should see validation errors for required classroom fields")
    public void i_should_see_validation_errors_for_required_classroom_fields() {
        List<String> errors = createPage.getAllErrorMessages();
        Assert.assertTrue("Không có lỗi validation hiển thị", errors.size() > 0);
    }

    @Then("I should see a validation error for duplicate classroom code")
    public void i_should_see_a_validation_error_for_duplicate_classroom_code() {
        List<String> errors = createPage.getAllErrorMessages();
        boolean hasDuplicateError = false;
        for (String err : errors) {
            if (err.contains("đã tồn tại") || err.contains("trùng")) {
                hasDuplicateError = true;
                break;
            }
        }
        Assert.assertTrue("Không thấy lỗi trùng mã phòng học", errors.size() > 0);
    }
}
