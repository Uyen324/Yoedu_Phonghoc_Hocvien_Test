package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.AdvancedSearchStudentsPage;
import pageObject.SearchStudentsPage;

import java.util.List;
import java.util.Map;

public class StudentSearchSteps {
    private WebDriver driver;
    private SearchStudentsPage basicSearchPage;
    private AdvancedSearchStudentsPage advancedSearchPage;

    public StudentSearchSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.basicSearchPage = new SearchStudentsPage(driver);
        this.advancedSearchPage = new AdvancedSearchStudentsPage(driver);
    }

    @When("I basic search student by {string} with value {string}")
    public void i_basic_search_student_by_with_value(String criteria, String value) {
        basicSearchPage.clearSearchInput();
        basicSearchPage.clickSearchBar();
        basicSearchPage.enterSearchContent(value);
    }

    @Then("the student search results should contain {string}")
    public void the_student_search_results_should_contain(String value) {
        List<Map<String, String>> results = basicSearchPage.getSearchResults();
        Assert.assertTrue("Không tìm thấy kết quả nào!", results.size() > 0);

        boolean found = false;
        for (Map<String, String> row : results) {
            if (row.get("code").contains(value) || row.get("name").contains(value) || 
                row.get("parentName").contains(value) || row.get("parentPhone").contains(value)) {
                found = true;
                break;
            }
        }
        Assert.assertTrue("Kết quả tìm kiếm không chứa giá trị mong đợi: " + value, found);
    }

    @When("I open advanced search for student")
    public void i_open_advanced_search_for_student() {
        advancedSearchPage.clickAdvancedSearchIcon();
    }

    @When("I fill in multiple advanced search criteria")
    public void i_fill_in_multiple_advanced_search_criteria() {
        advancedSearchPage.clickAdvancedSearchBar();
        advancedSearchPage.enterSearchContent("0912345678"); // Tìm theo người giới thiệu
    }

    @When("I click Search in advanced search")
    public void i_click_search_in_advanced_search() {
        advancedSearchPage.clickSearchButton();
    }

    @Then("the advanced student search results should match the criteria")
    public void the_advanced_student_search_results_should_match_the_criteria() {
        List<Map<String, String>> results = advancedSearchPage.getSearchResults();
        Assert.assertTrue("Kết quả tìm kiếm nâng cao trống!", results.size() > 0);
    }
}
