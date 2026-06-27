package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.SearchClassRoomPage;

import java.util.List;
import java.util.Map;

public class ClassroomSearchSteps {
    private WebDriver driver;
    private SearchClassRoomPage searchPage;

    public ClassroomSearchSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.searchPage = new SearchClassRoomPage(driver);
    }

    @When("I search classroom by {string} with value {string}")
    public void i_search_classroom_by_with_value(String criteria, String value) {
        searchPage.clearSearchInput();
        searchPage.clickSearchBar();
        searchPage.enterSearchContent(value);
    }

    @Then("the classroom search results should contain {string}")
    public void the_classroom_search_results_should_contain(String value) {
        List<Map<String, String>> results = searchPage.getSearchResults();
        Assert.assertTrue("Không tìm thấy kết quả nào!", results.size() > 0);
        
        boolean found = false;
        for (Map<String, String> row : results) {
            if (row.get("code").contains(value) || row.get("name").contains(value) || row.get("description").contains(value)) {
                found = true;
                break;
            }
        }
        Assert.assertTrue("Kết quả tìm kiếm không chứa giá trị mong đợi: " + value, found);
    }

    @When("I search classroom with invalid keyword {string}")
    public void i_search_classroom_with_invalid_keyword(String value) {
        searchPage.clearSearchInput();
        searchPage.clickSearchBar();
        searchPage.enterSearchContent(value);
    }

    @Then("the classroom search results should be empty")
    public void the_classroom_search_results_should_be_empty() {
        List<Map<String, String>> results = searchPage.getSearchResults();
        Assert.assertTrue("Mong đợi danh sách rỗng nhưng lại có kết quả!", results.isEmpty());
    }
}
