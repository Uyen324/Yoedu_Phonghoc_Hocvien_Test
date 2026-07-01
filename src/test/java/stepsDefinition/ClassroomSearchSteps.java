package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.ClassroomPage;

import java.util.List;
import java.util.Map;

public class ClassroomSearchSteps {
    private final ClassroomPage classroomPage;

    public ClassroomSearchSteps(ContextSteps contextSteps) {
        WebDriver driver = contextSteps.getDriver();
        this.classroomPage = new ClassroomPage(driver);
    }

    @When("I search classroom by {string} with value {string}")
    public void i_search_classroom_by_with_value(String criteria, String value) {
        classroomPage.clearSearchInput();
        classroomPage.clickSearchBar();
        classroomPage.enterSearchContent(value);
    }

    @Then("the classroom search results should contain {string}")
    public void the_classroom_search_results_should_contain(String value) {
        List<Map<String, String>> results = classroomPage.getSearchResults();
        Assert.assertTrue(results.size() > 0, "Không tìm thấy kết quả nào!");
        
        boolean found = false;
        for (Map<String, String> row : results) {
            if (row.get("code").contains(value) || row.get("name").contains(value) || row.get("description").contains(value)) {
                found = true;
                break;
            }
        }
        Assert.assertTrue(found, "Kết quả tìm kiếm không chứa giá trị mong đợi: " + value);
    }

    @When("I search classroom with invalid keyword {string}")
    public void i_search_classroom_with_invalid_keyword(String value) {
        classroomPage.clearSearchInput();
        classroomPage.clickSearchBar();
        classroomPage.enterSearchContent(value);
    }

    @Then("the classroom search results should be empty")
    public void the_classroom_search_results_should_be_empty() {
        List<Map<String, String>> results = classroomPage.getSearchResults();
        Assert.assertTrue(results.isEmpty(), "Mong đợi danh sách rỗng nhưng lại có kết quả!");
    }
}
