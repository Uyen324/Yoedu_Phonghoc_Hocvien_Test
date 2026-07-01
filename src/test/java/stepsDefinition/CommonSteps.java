package stepsDefinition;

import common.ContextSteps;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;
import pageObject.LoginPage;

public class CommonSteps {
    private final LoginPage loginPage;

    public CommonSteps(ContextSteps contextSteps) {
        WebDriver driver = contextSteps.getDriver();
        this.loginPage = new LoginPage(driver);
    }

    @Given("I log in as administrator")
    public void i_log_in_as_administrator() {
        loginPage.navigateToLoginPage();
        
        // Read credentials from properties file via System properties
        String username = System.getProperty("admin.username", "admin");
        String password = System.getProperty("admin.password", "admin@123");
        
        loginPage.fillUsernameAndPassword(username, password);
        loginPage.clickDangNhap();
    }
}
