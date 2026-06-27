package pageObject;

import common.CommonFunctions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.HashMap;
import java.util.Map;

public class ClassRoomDetailPage {
	WebDriver driver;
	CommonFunctions cf = new CommonFunctions();
	int timeout = Integer.parseInt(System.getProperty("objectTimeout"));

	private String currentClassCode;

	public ClassRoomDetailPage(WebDriver driver) {
		this.driver = driver;
	}

	// Hàm tìm tới Mã phòng học
	public void findClassByCode(String classCode) {
		currentClassCode = classCode;
		By row = By.xpath("//td/div[text()='" + classCode + "']");
		cf.waitUntilElementLocated(driver, row, timeout);
		System.out.println("Đã tìm thấy: " + classCode);
	}

	// Click nút Menu 3 Chấm
	public void clickMenu3Dot() {
		By menuBtn = By.xpath(
				"//td/div[text()='" + currentClassCode + "']" +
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

	// Click nút Xem
	public void clickXem() {
		try {
			By btnXem = By.xpath("//li[@role='menuitem'][.//span[normalize-space()='Xem']]");
			cf.waitUntilElementLocated(driver, btnXem, timeout);
			driver.findElement(btnXem).click();
			Thread.sleep(3000);
			System.out.println("Đã click Xem");
		} catch (Exception e) {
			Assert.fail("Không thể click Xem: " + e.getMessage());
		}
	}

	// Click nút Sửa
	public void clickSua() {
		try {
			By btnSua = By.xpath("//li[@role='menuitem'][.//span[normalize-space()='Sửa']]");
			cf.waitUntilElementLocated(driver, btnSua, timeout);
			driver.findElement(btnSua).click();
			Thread.sleep(3000);
			System.out.println("Đã click Sửa");
		} catch (Exception e) {
			Assert.fail("Không thể click Sửa: " + e.getMessage());
		}
	}

	// Method lấy dữ liệu chi tiết và trả về Map để so sánh với API
	public Map<String, String> verifyDataDisplayedAndReturnDetails() {
		Map<String, String> details = new HashMap<>();
		try {
			Thread.sleep(2000);

			By codeField = By.xpath("//label[contains(text(), 'Mã')]/following-sibling::div//input");
			WebElement codeElement = driver.findElement(codeField);
			String codeValue = codeElement.getAttribute("value");
			details.put("code", codeValue);

			By nameField = By.xpath("//label[contains(text(), 'Tên')]/following-sibling::div//input");
			WebElement nameElement = driver.findElement(nameField);
			String nameValue = nameElement.getAttribute("value");
			details.put("name", nameValue);

			By descriptionField = By.xpath("//label[contains(text(), 'Diễn giải')]/following-sibling::div//input");
			WebElement descriptionElement = driver.findElement(descriptionField);
			String descriptionValue = descriptionElement.getAttribute("value");
			details.put("description", descriptionValue);

			By maxStudentsField = By.xpath("//label[contains(text(), 'Số lượng học sinh')]/following-sibling::div//input");
			WebElement maxStudentsElement = driver.findElement(maxStudentsField);
			String maxStudentsValue = maxStudentsElement.getAttribute("value");
			details.put("maxStudents", maxStudentsValue);

			By facilityField = By.xpath("//label[contains(text(), 'Cơ Sở')]/following-sibling::div//input");
			WebElement facilityElement = driver.findElement(facilityField);
			String facilityValue = facilityElement.getAttribute("value");
			details.put("facility", facilityValue);

			By statusField = By.xpath("//label[contains(text(), 'Trạng thái')]/following-sibling::div//input");
			WebElement statusElement = driver.findElement(statusField);
			String statusValue = statusElement.getAttribute("value");
			details.put("status", statusValue);

			String imageSrc = "Không có ảnh";
			try {
				By imageField = By.xpath("//div[contains(@class, 'thumb')]//img");
				WebElement imageElement = driver.findElement(imageField);
				imageSrc = imageElement.getAttribute("src");
			} catch (Exception e) {
				// Không in log
			}
			details.put("image", imageSrc);


//			System.out.println("\n=== Chi Tiết Phòng Học (GUI) ===");
//			System.out.println("Mã: " + codeValue);
//			System.out.println("Tên: " + nameValue);
//			System.out.println("Diễn giải: " + descriptionValue);
//			System.out.println("Số lượng học sinh: " + maxStudentsValue);
//			System.out.println("Cơ sở: " + facilityValue);
//			System.out.println("Trạng thái: " + statusValue);
//			System.out.println("Hình ảnh: " + imageSrc);
//			System.out.println("================================\n");


			Assert.assertFalse("Mã phòng học không được hiển thị!", codeValue.isEmpty());
			Assert.assertFalse("Tên phòng học không được hiển thị!", nameValue.isEmpty());
			Assert.assertFalse("Cơ sở không được hiển thị!", facilityValue.isEmpty());

			System.out.println("Verify thành công: Chi tiết phòng học được hiển thị đầy đủ");
			return details;

		} catch (Exception e) {
			Assert.fail("Lỗi khi verify chi tiết phòng học: " + e.getMessage());
			return null;
		}
	}
}