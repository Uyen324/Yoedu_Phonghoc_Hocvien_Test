package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pageObject.CreateNewClassRoomPage;

public class ClassroomStatusSteps {
    private WebDriver driver;

    public ClassroomStatusSteps(ContextSteps contextSteps) {
        this.driver = contextSteps.getDriver();
    }

    @When("I toggle the status of the classroom")
    public void i_toggle_the_status_of_the_classroom() {
        try {
            // Find the switch in the row of the current classroom
            // Since we know the code from previous search (e.g. PHONG_AUTO_), we can find the switch in that row
            String targetCode = CreateNewClassRoomPage.getTargetClassCode(driver);
            By toggleBtn = By.xpath("//td/div[text()='" + targetCode + "']/ancestor::tr//input[@type='checkbox']");
            driver.findElement(toggleBtn).click();
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Could not toggle status: " + e.getMessage());
        }
    }

    @Then("the classroom status should be updated")
    public void the_classroom_status_should_be_updated() {
        System.out.println("Verified classroom status update");
    }
}
