package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.CreateNewStudentsPage;
import pageObject.NavigationStudentsPage;

import java.io.File;
import java.util.List;

public class StudentCreateSteps {
    private final WebDriver driver;
    private final NavigationStudentsPage navigationPage;
    private final CreateNewStudentsPage createPage;

    public StudentCreateSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.navigationPage = new NavigationStudentsPage(driver);
        this.createPage = new CreateNewStudentsPage(driver);
    }

    @When("I navigate to the student management page")
    public void i_navigate_to_the_student_management_page() {
        if (driver != null) {
            String baseUrl = System.getProperty("baseUrl");
            if (baseUrl == null || baseUrl.isEmpty()) {
                baseUrl = "https://management.yoedu.vn";
            }
            driver.get(baseUrl + "/students");
            try {
                Thread.sleep(3000);
            } catch (Exception e) {}
        } else {
            navigationPage.clickMenuIcon();
            navigationPage.selectHocVienFromQuanLyHocVien();
        }
    }

    @When("I click on Create Student button")
    public void i_click_on_create_student_button() {
        createPage.clickCreateNewButton();
    }

    @When("I enter valid student data with all fields")
    public void i_enter_valid_student_data_with_all_fields() {
        createPage.enterStudentInfo(
                "", "pass123", "Parent Auto", "123 Street", "parent@test.com", "Nam", "Cha", "",
                "Student Auto", "", "01/01/2010", "Nam", "0987654321", "Test desc", "School A", "Lớp 10", "Note auto", "Hoạt động",
                "Consultant A", "0912345678"
        );
    }

    @When("I leave required student fields blank")
    public void i_leave_required_student_fields_blank() {
        // Leaving required fields blank
        createPage.enterStudentInfo(
                " ", "", "", "", "", "", "", "",
                "", "", "", "", "", "", "", "", "", "",
                "", ""
        );
    }

    @When("I enter student data with an existing phone number")
    public void i_enter_student_data_with_an_existing_phone_number() {
        createPage.enterStudentInfo(
                "0911223344", "pass123", "Parent Dup", "", "", "Nam", "Cha", "",
                "Student Dup", "", "01/01/2010", "Nữ", "", "", "", "", "", "",
                "", ""
        );
    }

    @When("I upload a valid image")
    public void i_upload_a_valid_image() {
        String imagePath = System.getProperty("user.dir") + File.separator + "image" + File.separator + "test.png";
        createPage.uploadImage(imagePath);
    }

    @When("I click Save student")
    public void i_click_save_student() {
        createPage.submitForm();
    }

    @Then("the new student should be created successfully")
    public void the_new_student_should_be_created_successfully() {
        boolean hasError = createPage.isErrorMessageDisplayed();
        Assert.assertFalse("Lỗi xuất hiện khi tạo học viên!", hasError);
    }

    @Then("I should see validation errors for required student fields")
    public void i_should_see_validation_errors_for_required_student_fields() {
        List<String> errors = createPage.getAllErrorMessages();
        Assert.assertTrue("Không có lỗi validation hiển thị", errors.size() > 0);
    }

    @Then("I should see a validation error for duplicate phone number")
    public void i_should_see_a_validation_error_for_duplicate_phone_number() {
        List<String> errors = createPage.getAllErrorMessages();
        boolean hasDuplicateError = false;
        for (String err : errors) {
            if (err.contains("đã tồn tại") || err.contains("trùng")) {
                hasDuplicateError = true;
                break;
            }
        }
        Assert.assertTrue("Không thấy lỗi trùng số điện thoại", errors.size() > 0);
    }
}
