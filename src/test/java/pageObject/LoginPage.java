package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class LoginPage extends BasePage {

    // Locators
    private final By inputUsername = By.name("email");
    private final By inputPassword = By.name("password");
    private final By btnDangNhap = By.xpath("//*[@id=\"root\"]/div/main/div/form/button");
    private final By menuIcon = By.cssSelector("[data-testid='MenuIcon']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToLoginPage() {
        String baseUrl = System.getProperty("baseUrl");
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = "https://management.yoedu.vn";
        }
        driver.get(baseUrl + "/");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void fillUsernameAndPassword(String username, String password) {
        try {
            waitVisible(inputUsername);
            Thread.sleep(2000); // React rendering safety margin
            
            driver.findElement(inputUsername).clear();
            driver.findElement(inputUsername).sendKeys(username);
            
            Thread.sleep(2000); // React rendering safety margin
            
            driver.findElement(inputPassword).clear();
            driver.findElement(inputPassword).sendKeys(password);
        } catch (Exception e) {
            Assert.fail("Không thể nhập username/password: " + e.getMessage());
        }
    }

    public void clickDangNhap() {
        try {
            waitClickable(btnDangNhap);
            Thread.sleep(2000);
            driver.findElement(btnDangNhap).click();
            
            // Wait until the login succeeds and navigates to the dashboard (menu icon is visible)
            WebDriverWait loginWait = new WebDriverWait(driver, Duration.ofSeconds(15));
            loginWait.until(ExpectedConditions.visibilityOfElementLocated(menuIcon));
            System.out.println("Đăng nhập thành công và đã xuất hiện menu icon.");
        } catch (Exception e) {
            Assert.fail("Không thể click nút Đăng nhập hoặc đăng nhập thất bại: " + e.getMessage());
        }
    }
}