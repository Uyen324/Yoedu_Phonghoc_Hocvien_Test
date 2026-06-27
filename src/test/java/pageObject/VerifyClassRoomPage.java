package pageObject;

import common.CommonFunctions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class VerifyClassRoomPage {
	WebDriver driver;
	CommonFunctions cf = new CommonFunctions();
	int timeout = Integer.parseInt(System.getProperty("objectTimeout"));

	// Locator cho bảng dữ liệu phòng học
	By tableRows = By.cssSelector("tbody tr");

	public VerifyClassRoomPage(WebDriver driver) {
		this.driver = driver;
	}

	private void reloadPage() {
		try {
			driver.navigate().refresh();
			Thread.sleep(2000);
			System.out.println("Đã reload trang");
		} catch (Exception e) {
			System.out.println("Cảnh báo: Không thể reload trang - " + e.getMessage());
		}
	}

	// Kiểm tra phòng học có tồn tại trong trang hiện tại hay không (theo mã phòng học)
	private boolean checkExistsInCurrentPage(String classCode) {
		List<WebElement> rows = driver.findElements(tableRows);

		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.tagName("td"));
			if (cells.size() >= 2) {
				// cells.get(1) là cột Mã phòng học
				String code = cells.get(1).getText().trim();
				if (code.equals(classCode)) {
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * Reload trang rồi kiểm tra phòng học theo MÃ PHÒNG HỌC
	 * @param classCode Mã phòng học cần kiểm tra (VD: PH010)
	 * @param shouldExist true = mong đợi tồn tại, false = mong đợi không tồn tại
	 */
	public void verifyClassroomWithReload(String classCode, boolean shouldExist) {
		try {
			reloadPage();
			cf.waitUntilElementLocated(driver, tableRows, timeout);
			Thread.sleep(2000);

			boolean exists = checkExistsInCurrentPage(classCode);

			if (shouldExist) {
				Assert.assertTrue(
						"Không tìm thấy phòng học '" + classCode + "' sau khi reload!",
						exists
				);
				System.out.println("Phòng học '" + classCode + "' tồn tại trong danh sách.");
			} else {
				Assert.assertFalse(
						"Tìm thấy phòng học '" + classCode + "' sau khi reload!",
						exists
				);
				System.out.println("Phòng học '" + classCode + "' không tồn tại trong danh sách.");
			}

		} catch (Exception e) {
			Assert.fail("Lỗi khi verify dữ liệu theo mã phòng học: " + e.getMessage());
		}
	}
}
