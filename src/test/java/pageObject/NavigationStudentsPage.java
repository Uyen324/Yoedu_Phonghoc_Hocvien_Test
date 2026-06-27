package pageObject;

import common.CommonFunctions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavigationStudentsPage {
	WebDriver driver;
	CommonFunctions commonFunction = new CommonFunctions();
	int timeOut = Integer.parseInt(System.getProperty("objectTimeout"));

	// Locator cho menu icon (sidebar)
	By menuIcon = By.cssSelector("[data-testid='MenuIcon']");

	public NavigationStudentsPage(WebDriver driver) {
		this.driver = driver;
	}

	// Click menu Icon
	public void clickMenuIcon() {
		try {
			commonFunction.waitUntilElementLocated(driver, menuIcon, timeOut);
			driver.findElement(menuIcon).click();
			// Chờ một chút để sidebar mở ra (tuỳ chỉnh)
			Thread.sleep(2000);
		} catch (Exception e) {
			Assert.fail("Không thể click menu icon: " + e.getMessage());
		}
	}

	// Các locator cho Menu Quản lý học viên -> Học viên
	By quanLyHocVienMenu = By.xpath("//*[contains(text(),'Quản lý học viên')]");
	By hocVienMenu = By.xpath("//*[contains(text(),'Học viên')]");

	public void selectHocVienFromQuanLyHocVien() {
		try {
			// Click "Quản lý học viên"
			commonFunction.waitUntilElementLocated(driver, quanLyHocVienMenu, timeOut);
			driver.findElement(quanLyHocVienMenu).click();
			Thread.sleep(2000); // chờ menu con xuất hiện

			// Click "Học viên"
			commonFunction.waitUntilElementLocated(driver, hocVienMenu, timeOut);
			driver.findElement(hocVienMenu).click();
		} catch (Exception e) {
			Assert.fail("Không thể chọn Quản lý học viên -> Học viên: " + e.getMessage());
		}
	}
}