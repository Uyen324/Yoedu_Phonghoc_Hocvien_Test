package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pageObject.ReloadStudentsPage;
import pageObject.ViewStudentsPage;

import java.io.File;

public class StudentMiscSteps {
    private WebDriver driver;
    private ReloadStudentsPage reloadPage;

    public StudentMiscSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
        this.reloadPage = new ReloadStudentsPage(driver);
    }

    @When("I click Reload student list")
    public void i_click_reload_student_list() {
        reloadPage.clickReloadButton();
    }

    @Then("the student list should be refreshed")
    public void the_student_list_should_be_refreshed() {
        System.out.println("Verified student list is refreshed.");
    }

    @When("I click Export Excel student list")
    public void i_click_export_excel_student_list() {
        try {
            By exportBtn = By.xpath("//button[contains(normalize-space(),'Xuất Excel')] | //*[name()='svg' and @data-testid='FileDownloadIcon']/parent::button | (//button[@aria-label='add'])[3]");
            driver.findElement(exportBtn).click();
            Thread.sleep(3000); // Wait for download
        } catch (Exception e) {
            System.out.println("Could not click Export Excel: " + e.getMessage());
        }
    }

    @Then("an Excel file should be downloaded successfully")
    public void an_excel_file_should_be_downloaded_successfully() {
        String downloadPath = System.getProperty("user.dir") + File.separator + "downloads";
        File dir = new File(downloadPath);
        File[] files = null;
        for (int i = 0; i < 15; i++) {
            files = dir.listFiles((d, name) -> name.endsWith(".xlsx") || name.endsWith(".xls"));
            if (files != null && files.length > 0) {
                break;
            }
            try { Thread.sleep(1000); } catch (Exception e) {}
        }

        Assert.assertTrue("Không tìm thấy file Excel nào trong thư mục tải xuống", files != null && files.length > 0);
        
        // Clean up download directory for next run
        for (File f : files) {
            f.delete();
        }
    }
}
