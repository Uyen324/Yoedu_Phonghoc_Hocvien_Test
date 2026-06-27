package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;
import pageObject.LoginPage;

public class CommonSteps {
    private ContextSteps contextSteps;
    private LoginPage loginPage;
    private WebDriver driver;

    public CommonSteps(ContextSteps contextSteps) {
        this.contextSteps = contextSteps;
        this.driver = contextSteps.getDriver();
        this.loginPage = new LoginPage(driver);
    }

    @Given("I log in as administrator")
    public void i_log_in_as_administrator() {
        driver.get("https://management.yoedu.vn/");
        loginPage.fillUsernameAndPassword("admin", "admin@123");
        loginPage.clickDangNhap();
    }
}
