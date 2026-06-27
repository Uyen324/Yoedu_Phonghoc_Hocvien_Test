package pageObject;

import common.CommonFunctions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DeleteStudentsPage {
	WebDriver driver;
	CommonFunctions cf = new CommonFunctions();
	int timeout = Integer.parseInt(System.getProperty("objectTimeout"));
	private String currentStudentCode;

	public DeleteStudentsPage(WebDriver driver) {
		this.driver = driver;
	}

	// Hàm tìm tới Mã học viên
	public void findStudentByCode(String studentCode) {
		currentStudentCode = studentCode;
		By row = By.xpath("//td/div[text()='" + studentCode + "']");
		cf.waitUntilElementLocated(driver, row, timeout);
		System.out.println("Đã tìm thấy học viên: " + studentCode);
	}

	// Click nút Menu 3 Chấm
	public void clickMenu3Dot() {
		if (currentStudentCode == null || currentStudentCode.isEmpty()) {
			currentStudentCode = CreateNewStudentsPage.getTargetStudentCode(driver);
		}
		By menuBtn = By.xpath(
				"//td/div[text()='" + currentStudentCode + "']" +
						"/parent::td/following-sibling::td//*[name()='svg' and @data-testid='MoreHorizIcon']"
		);
		cf.waitUntilElementLocated(driver, menuBtn, timeout);
		driver.findElement(menuBtn).click();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Đã click menu 3 chấm");
	}

	// Click nút Xóa
	public void clickXoa() {
		try {
			By btnXoa = By.xpath("//li[@role='menuitem'][.//span[normalize-space()='Xóa']]");
			cf.waitUntilElementLocated(driver, btnXoa, timeout);
			driver.findElement(btnXoa).click();
			Thread.sleep(2000);
			System.out.println("Đã click Xóa");
		} catch (Exception e) {
			Assert.fail("Không thể click Xóa: " + e.getMessage());
		}
	}

	// Hủy thao tác Xóa
	public void clickDong() {
		try {
			By btnDong = By.xpath("//button[normalize-space()='Đóng']");
			cf.waitUntilElementLocated(driver, btnDong, timeout);
			driver.findElement(btnDong).click();
			Thread.sleep(2000);
			System.out.println("Đã click nút Đóng - hủy thao tác xóa");
		} catch (Exception e) {
			Assert.fail("Không thể click nút Đóng: " + e.getMessage());
		}
	}

	// Xác nhận Xóa
	public void xacNhanXoa() {
		try {
			By btnXacNhanXoa = By.xpath("//button[normalize-space()='Xóa']");
			cf.waitUntilElementLocated(driver, btnXacNhanXoa, timeout);
			driver.findElement(btnXacNhanXoa).click();
			Thread.sleep(2000);
			System.out.println("Đã xác nhận xóa thành công");
		} catch (Exception e) {
			Assert.fail("Không thể xác nhận xóa: " + e.getMessage());
		}
	}
}