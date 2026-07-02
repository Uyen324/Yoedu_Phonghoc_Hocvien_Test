package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.StudentPage;

import java.io.File;

public class StudentMiscSteps {
    private final StudentPage studentPage;

    public StudentMiscSteps(ContextSteps contextSteps) {
        WebDriver driver = contextSteps.getDriver();
        this.studentPage = new StudentPage(driver);
    }

    @When("I click Reload student list")
    public void i_click_reload_student_list() {
        studentPage.clickReloadButton();
    }

    @Then("the student list should be refreshed")
    public void the_student_list_should_be_refreshed() {
        Assert.assertTrue(studentPage.isStudentListDisplayed(), "Student list is not displayed after refreshing!");
    }

    @When("I click Export Excel student list")
    public void i_click_export_excel_student_list() {
        studentPage.clickExportButton();
    }

    @Then("an Excel file should be downloaded successfully")
    public void an_excel_file_should_be_downloaded_successfully() {
        String downloadPath = System.getProperty("user.dir") + File.separator + "downloads";
        File dir = new File(downloadPath);
        
        org.openqa.selenium.support.ui.FluentWait<File> fileWait = new org.openqa.selenium.support.ui.FluentWait<>(dir)
                .withTimeout(java.time.Duration.ofSeconds(15))
                .pollingEvery(java.time.Duration.ofMillis(500))
                .ignoring(Exception.class);

        File[] downloadedFiles = fileWait.until(d -> {
            File[] fList = d.listFiles((dirPath, name) -> name.endsWith(".xlsx") || name.endsWith(".xls"));
            return (fList != null && fList.length > 0) ? fList : null;
        });

        Assert.assertTrue(downloadedFiles != null && downloadedFiles.length > 0, "Không tìm thấy file Excel nào trong thư mục tải xuống");
        
        // Clean up download directory for next run
        for (File f : downloadedFiles) {
            f.delete();
        }
    }
}
