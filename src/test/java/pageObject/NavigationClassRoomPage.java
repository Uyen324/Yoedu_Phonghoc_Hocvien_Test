package pageObject;

import common.CommonFunctions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavigationClassRoomPage {
	WebDriver driver;
	CommonFunctions commonFunction = new CommonFunctions();
	int timeOut = Integer.parseInt(System.getProperty("objectTimeout"));

	// Locator cho menu icon (sidebar)
	By menuIcon = By.cssSelector("[data-testid='MenuIcon']");

	public NavigationClassRoomPage(WebDriver driver) {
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

	// Các locator cho Menu bạn muốn hướng tới Dữ liệu nền -> Phòng học
	By duLieuNenMenu =  By.xpath("//*[contains(text(),'Dữ liệu nền')]");
	By phongHocMenu = By.xpath("//*[contains(text(),'Phòng học')]");

	public void selectPhongHocFromDuLieuNen() {
		try {
			// Click "Dữ liệu nền"
			commonFunction.waitUntilElementLocated(driver, duLieuNenMenu, timeOut);
			driver.findElement(duLieuNenMenu).click();
			Thread.sleep(2000); // chờ menu con xuất hiện

			// Click "Phòng học"
			commonFunction.waitUntilElementLocated(driver, phongHocMenu, timeOut);
			driver.findElement(phongHocMenu).click();
		} catch (Exception e) {
			Assert.fail("Không thể chọn Dữ liệu nền -> Phòng học: " + e.getMessage());
		}
	}
}