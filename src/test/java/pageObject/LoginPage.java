package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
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
        navigateTo(baseUrl + "/");
        waitVisible(inputUsername);
    }

    public void fillUsernameAndPassword(String username, String password) {
        try {
            type(inputUsername, username);
            type(inputPassword, password);
        } catch (Exception e) {
            throw new RuntimeException("Không thể nhập username/password: " + e.getMessage(), e);
        }
    }

    public void clickDangNhap() {
        try {
            click(btnDangNhap);
            waitVisible(menuIcon);
            System.out.println("Đăng nhập thành công và đã xuất hiện menu icon.");
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Đăng nhập hoặc đăng nhập thất bại: " + e.getMessage(), e);
        }
    }
}