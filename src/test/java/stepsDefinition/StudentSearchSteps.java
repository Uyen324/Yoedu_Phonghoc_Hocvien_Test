package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.StudentPage;

import java.util.List;
import java.util.Map;

public class StudentSearchSteps {
    private final StudentPage studentPage;

    public StudentSearchSteps(ContextSteps contextSteps) {
        WebDriver driver = contextSteps.getDriver();
        this.studentPage = new StudentPage(driver);
    }

    @When("I basic search student by {string} with value {string}")
    public void i_basic_search_student_by_with_value(String criteria, String value) {
        studentPage.clearSearchInput();
        studentPage.clickSearchBar();
        studentPage.enterSearchContent(value);
    }

    @Then("the student search results should contain {string}")
    public void the_student_search_results_should_contain(String value) {
        List<Map<String, String>> results = studentPage.getSearchResults();
        Assert.assertTrue(results.size() > 0, "Không tìm thấy kết quả nào!");

        boolean found = false;
        for (Map<String, String> row : results) {
            if (row.get("code").contains(value) || row.get("name").contains(value) || 
                row.get("parentName").contains(value) || row.get("parentPhone").contains(value)) {
                found = true;
                break;
            }
        }
        Assert.assertTrue(found, "Kết quả tìm kiếm không chứa giá trị mong đợi: " + value);
    }

    @When("I open advanced search for student")
    public void i_open_advanced_search_for_student() {
        studentPage.clickAdvancedSearchIcon();
    }

    @When("I fill in multiple advanced search criteria")
    public void i_fill_in_multiple_advanced_search_criteria() {
        studentPage.clickAdvancedSearchBar();
        String referrerPhone = System.getProperty("student.default.referrerPhone", "0912345678");
        studentPage.enterAdvancedSearchContent(referrerPhone); // Search by referrer phone number
    }

    @When("I click Search in advanced search")
    public void i_click_search_in_advanced_search() {
        studentPage.clickSearchButton();
    }

    @Then("the advanced student search results should match the criteria")
    public void the_advanced_student_search_results_should_match_the_criteria() {
        List<Map<String, String>> results = studentPage.getSearchResults();
        Assert.assertTrue(results.size() > 0, "Kết quả tìm kiếm nâng cao trống!");
    }
}
