package pageObject;

import common.CommonFunctions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	CommonFunctions commonFunction = new CommonFunctions();
	int timeOut = Integer.parseInt(System.getProperty("objectTimeout"));

	// Các selector ở trang đăng nhập Tài Khoản YoEdu
	By inputUsername = By.name("email");
	By inputPassword = By.name("password");
	By btnDangNhap = By.xpath("//*[@id=\"root\"]/div/main/div/form/button");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public void fillUsernameAndPassword(String username, String password) {
		try {
			commonFunction.waitUntilElementLocated(driver, inputUsername, timeOut);
			Thread.sleep(2000);
			driver.findElement(inputUsername).sendKeys(username);
			Thread.sleep(2000);
			driver.findElement(inputPassword).sendKeys(password);
		} catch (Exception e) {
			Assert.fail("Không thể nhập username/password: " + e.getMessage());
		}
	}

	// Click nút Đăng Nhập
	public void clickDangNhap() {
		try {
			commonFunction.waitUntilElementLocated(driver, btnDangNhap, timeOut);
			Thread.sleep(2000);
			driver.findElement(btnDangNhap).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			Assert.fail("Không thể click nút Đăng nhập: " + e.getMessage());
		}
	}
}