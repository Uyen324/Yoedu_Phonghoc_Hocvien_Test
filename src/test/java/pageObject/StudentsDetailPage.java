package pageObject;

import common.CommonFunctions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.HashMap;
import java.util.Map;

public class StudentsDetailPage {
	WebDriver driver;
	CommonFunctions cf = new CommonFunctions();
	int timeout = Integer.parseInt(System.getProperty("objectTimeout"));

	private String currentStudentCode;

	public StudentsDetailPage(WebDriver driver) {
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
			By btnSua = By.xpath("//li[@role='menuitem'][.//span[starts-with(normalize-space(),'S')]]");
			cf.waitUntilElementLocated(driver, btnSua, timeout);
			driver.findElement(btnSua).click();
			Thread.sleep(3000);
			System.out.println("Đã click Sửa");
		} catch (Exception e) {
			Assert.fail("Không thể click Sửa: " + e.getMessage());
		}
	}

	// Lấy dữ liệu chi tiết học viên và verify (phiên bản cũ giữ lại)
	public void verifyDataDisplayedWithAssert() {
		try {
			Thread.sleep(2000);

			// === Thông tin Phụ huynh ===
			By parentNameField = By.xpath("//p[contains(text(),'Thông tin PHHS')]/following::div//p[contains(@class,'info-line__name') and text()='Họ và Tên:']/following-sibling::p");
			WebElement parentNameElement = driver.findElement(parentNameField);
			String parentNameValue = parentNameElement.getText().trim();

			By parentPhoneField = By.xpath("//p[contains(text(),'Thông tin PHHS')]/following::div//p[contains(@class,'info-line__name') and text()='Số điện thoại:']/following-sibling::p");
			WebElement parentPhoneElement = driver.findElement(parentPhoneField);
			String parentPhoneValue = parentPhoneElement.getText().trim();

			By parentGenderField = By.xpath("//p[contains(text(),'Thông tin PHHS')]/following::div//p[contains(@class,'info-line__name') and text()='Giới tính:']/following-sibling::p");
			WebElement parentGenderElement = driver.findElement(parentGenderField);
			String parentGenderValue = parentGenderElement.getText().trim();

			// === Thông tin Học viên ===
			By studentNameField = By.xpath("//p[contains(text(),'Thông tin Học sinh')]/following::div//p[contains(@class,'info-line__name') and text()='Họ và Tên:']/following-sibling::p");
			WebElement studentNameElement = driver.findElement(studentNameField);
			String studentNameValue = studentNameElement.getText().trim();

			By studentCodeField = By.xpath("//p[contains(text(),'Thông tin Học sinh')]/following::div//p[contains(@class,'info-line__name') and text()='Mã học viên:']/following-sibling::p");
			WebElement studentCodeElement = driver.findElement(studentCodeField);
			String studentCodeValue = studentCodeElement.getText().trim();

			By birthdayField = By.xpath("//p[contains(text(),'Thông tin Học sinh')]/following::div//p[contains(@class,'info-line__name') and text()='Ngày sinh:']/following-sibling::p");
			WebElement birthdayElement = driver.findElement(birthdayField);
			String birthdayValue = birthdayElement.getText().trim();

			By studentGenderField = By.xpath("//p[contains(text(),'Thông tin Học sinh')]/following::div//p[contains(@class,'info-line__name') and text()='Giới tính:']/following-sibling::p");
			WebElement studentGenderElement = driver.findElement(studentGenderField);
			String studentGenderValue = studentGenderElement.getText().trim();

			System.out.println("\n=== Chi Tiết Học Viên ===");
			System.out.println("--- Thông tin Phụ huynh ---");
			System.out.println("Tên PH: " + parentNameValue);
			System.out.println("SĐT PH: " + parentPhoneValue);
			System.out.println("Giới tính PH: " + parentGenderValue);
			System.out.println("--- Thông tin Học viên ---");
			System.out.println("Mã HV: " + studentCodeValue);
			System.out.println("Tên HV: " + studentNameValue);
			System.out.println("Ngày sinh: " + birthdayValue);
			System.out.println("Giới tính: " + studentGenderValue);
			System.out.println("======\n");

			// Kiểm tra các trường bắt buộc
			Assert.assertFalse("Tên phụ huynh không được hiển thị!", parentNameValue.isEmpty());
			Assert.assertFalse("SĐT phụ huynh không được hiển thị!", parentPhoneValue.isEmpty());
			Assert.assertFalse("Giới tính phụ huynh không được hiển thị!", parentGenderValue.isEmpty());
			Assert.assertFalse("Tên học viên không được hiển thị!", studentNameValue.isEmpty());
			Assert.assertFalse("Mã học viên không được hiển thị!", studentCodeValue.isEmpty());
			Assert.assertFalse("Ngày sinh không được hiển thị!", birthdayValue.isEmpty());
			Assert.assertFalse("Giới tính học viên không được hiển thị!", studentGenderValue.isEmpty());

			System.out.println("Verify thành công: Chi tiết học viên được hiển thị đầy đủ");

		} catch (Exception e) {
			Assert.fail("Lỗi khi verify chi tiết học viên: " + e.getMessage());
		}
	}

	// Method mới: Lấy dữ liệu chi tiết và trả về Map để so sánh với API
	public Map<String, String> verifyDataDisplayedAndReturnDetails() {
		Map<String, String> details = new HashMap<>();
		try {
			Thread.sleep(2000);

			// === Thông tin Phụ huynh ===
			By parentNameField = By.xpath("//p[contains(text(),'Thông tin PHHS')]/following::div//p[contains(@class,'info-line__name') and text()='Họ và Tên:']/following-sibling::p");
			WebElement parentNameElement = driver.findElement(parentNameField);
			String parentNameValue = parentNameElement.getText().trim();
			details.put("parentName", parentNameValue);

			By parentPhoneField = By.xpath("//p[contains(text(),'Thông tin PHHS')]/following::div//p[contains(@class,'info-line__name') and text()='Số điện thoại:']/following-sibling::p");
			WebElement parentPhoneElement = driver.findElement(parentPhoneField);
			String parentPhoneValue = parentPhoneElement.getText().trim();
			details.put("parentPhone", parentPhoneValue);

			By parentGenderField = By.xpath("//p[contains(text(),'Thông tin PHHS')]/following::div//p[contains(@class,'info-line__name') and text()='Giới tính:']/following-sibling::p");
			WebElement parentGenderElement = driver.findElement(parentGenderField);
			String parentGenderValue = parentGenderElement.getText().trim();
			details.put("parentGender", parentGenderValue);

			// === Thông tin Học viên ===
			By studentNameField = By.xpath("//p[contains(text(),'Thông tin Học sinh')]/following::div//p[contains(@class,'info-line__name') and text()='Họ và Tên:']/following-sibling::p");
			WebElement studentNameElement = driver.findElement(studentNameField);
			String studentNameValue = studentNameElement.getText().trim();
			details.put("name", studentNameValue);

			By studentCodeField = By.xpath("//p[contains(text(),'Thông tin Học sinh')]/following::div//p[contains(@class,'info-line__name') and text()='Mã học viên:']/following-sibling::p");
			WebElement studentCodeElement = driver.findElement(studentCodeField);
			String studentCodeValue = studentCodeElement.getText().trim();
			details.put("code", studentCodeValue);

			By birthdayField = By.xpath("//p[contains(text(),'Thông tin Học sinh')]/following::div//p[contains(@class,'info-line__name') and text()='Ngày sinh:']/following-sibling::p");
			WebElement birthdayElement = driver.findElement(birthdayField);
			String birthdayValue = birthdayElement.getText().trim();
			details.put("birthday", birthdayValue);

			By studentGenderField = By.xpath("//p[contains(text(),'Thông tin Học sinh')]/following::div//p[contains(@class,'info-line__name') and text()='Giới tính:']/following-sibling::p");
			WebElement studentGenderElement = driver.findElement(studentGenderField);
			String studentGenderValue = studentGenderElement.getText().trim();
			details.put("gender", studentGenderValue);


			// Kiểm tra các trường bắt buộc
			Assert.assertFalse("Tên phụ huynh không được hiển thị!", parentNameValue.isEmpty());
			Assert.assertFalse("SĐT phụ huynh không được hiển thị!", parentPhoneValue.isEmpty());
			Assert.assertFalse("Giới tính phụ huynh không được hiển thị!", parentGenderValue.isEmpty());
			Assert.assertFalse("Tên học viên không được hiển thị!", studentNameValue.isEmpty());
			Assert.assertFalse("Mã học viên không được hiển thị!", studentCodeValue.isEmpty());
			Assert.assertFalse("Ngày sinh không được hiển thị!", birthdayValue.isEmpty());
			Assert.assertFalse("Giới tính học viên không được hiển thị!", studentGenderValue.isEmpty());

			System.out.println("Verify thành công: Chi tiết học viên được hiển thị đầy đủ");
			return details;

		} catch (Exception e) {
			Assert.fail("Lỗi khi verify chi tiết học viên: " + e.getMessage());
			return null;
		}
	}
}