package pageObject;

import common.CommonFunctions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class VerifyStudentsPage {
	WebDriver driver;
	CommonFunctions cf = new CommonFunctions();
	int timeout = Integer.parseInt(System.getProperty("objectTimeout"));

	// Locator cho bảng dữ liệu học viên
	By tableRows = By.cssSelector("tbody tr");

	public VerifyStudentsPage(WebDriver driver) {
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

	// Kiểm tra học viên có tồn tại trong trang hiện tại hay không (theo mã học viên)
	private boolean checkExistsInCurrentPage(String studentCode) {
		List<WebElement> rows = driver.findElements(tableRows);

		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.tagName("td"));
			if (cells.size() >= 2) {
				// cells.get(1) là cột Mã học viên
				String code = cells.get(1).getText().trim();
				if (code.equals(studentCode)) {
					return true;
				}
			}
		}
		return false;
	}

	// Kiểm tra học viên có tồn tại trong trang hiện tại hay không (theo tên học viên)
	private boolean checkExistsByNameInCurrentPage(String studentName) {
		List<WebElement> rows = driver.findElements(tableRows);

		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.tagName("td"));
			if (cells.size() >= 3) {
				// cells.get(2) là cột Tên học viên
				String name = cells.get(2).getText().trim();
				if (name.equals(studentName)) {
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * Reload trang rồi kiểm tra học viên theo MÃ HỌC VIÊN
	 * @param studentCode Mã học viên cần kiểm tra (VD: HV1002)
	 * @param shouldExist true = mong đợi tồn tại, false = mong đợi không tồn tại
	 */
	public void verifyStudentWithReload(String studentCode, boolean shouldExist) {
		try {
			reloadPage();
			cf.waitUntilElementLocated(driver, tableRows, timeout);
			Thread.sleep(2000);

			boolean exists = checkExistsInCurrentPage(studentCode);

			if (shouldExist) {
				Assert.assertTrue(
						"Không tìm thấy học viên '" + studentCode + "' sau khi reload!",
						exists
				);
				System.out.println("Học viên '" + studentCode + "' tồn tại trong danh sách.");
			} else {
				Assert.assertFalse(
						"Tìm thấy học viên '" + studentCode + "' sau khi reload!",
						exists
				);
				System.out.println("Học viên '" + studentCode + "' không tồn tại trong danh sách.");
			}

		} catch (Exception e) {
			Assert.fail("Lỗi khi verify dữ liệu theo mã học viên: " + e.getMessage());
		}
	}

	/**
	 * Reload trang rồi kiểm tra học viên theo TÊN HỌC VIÊN
	 * @param studentName Tên học viên cần kiểm tra
	 * @param shouldExist true = mong đợi tồn tại, false = mong đợi không tồn tại
	 */
	public void verifyStudentByNameWithReload(String studentName, boolean shouldExist) {
		try {
			reloadPage();
			cf.waitUntilElementLocated(driver, tableRows, timeout);
			Thread.sleep(2000);

			boolean exists = checkExistsByNameInCurrentPage(studentName);

			if (shouldExist) {
				Assert.assertTrue(
						"Không tìm thấy học viên có tên '" + studentName + "' sau khi reload!",
						exists
				);
				System.out.println("Học viên có tên '" + studentName + "' tồn tại trong danh sách.");
			} else {
				Assert.assertFalse(
						"Tìm thấy học viên có tên '" + studentName + "' sau khi reload!",
						exists
				);
				System.out.println("Học viên có tên '" + studentName + "' không tồn tại trong danh sách.");
			}

		} catch (Exception e) {
			Assert.fail("Lỗi khi verify dữ liệu theo tên học viên: " + e.getMessage());
		}
	}

	// ==================== LẤY MÃ HỌC VIÊN TỪ BẢNG ====================

	/**
	 * Lấy mã học viên đầu tiên trong bảng (sau khi tạo mới)
	 * @return Mã học viên đầu tiên, hoặc null nếu không có
	 */
	public String getFirstStudentCodeFromTable() {
		try {
			Thread.sleep(2000);

			// Tìm tất cả dòng trong bảng (tbody tr)
			List<WebElement> rows = driver.findElements(tableRows);

			if (!rows.isEmpty()) {
				// Lấy dòng đầu tiên
				WebElement firstRow = rows.get(0);
				List<WebElement> cells = firstRow.findElements(By.tagName("td"));

				if (cells.size() >= 2) {
					// Cột thứ 2 (index 1) là Mã học viên
					String code = cells.get(1).getText().trim();
					System.out.println("Lấy mã học viên từ bảng: " + code);
					return code;
				}
			}
			return null;
		} catch (Exception e) {
			System.out.println("Không thể lấy mã học viên từ bảng: " + e.getMessage());
			return null;
		}
	}

	/**
	 * Lấy mã học viên theo tên học viên
	 * @param studentName Tên học viên cần tìm
	 * @return Mã học viên tìm thấy, hoặc null nếu không có
	 */
	public String getStudentCodeByName(String studentName) {
		try {
			Thread.sleep(2000);

			List<WebElement> rows = driver.findElements(tableRows);
			for (WebElement row : rows) {
				List<WebElement> cells = row.findElements(By.tagName("td"));
				if (cells.size() >= 3) {
					// Cột thứ 3 (index 2) là Tên học viên
					String name = cells.get(2).getText().trim();
					if (name.equals(studentName)) {
						// Cột thứ 2 (index 1) là Mã học viên
						String code = cells.get(1).getText().trim();
						System.out.println("Tìm thấy học viên '" + studentName + "' với mã: " + code);
						return code;
					}
				}
			}
			return null;
		} catch (Exception e) {
			System.out.println("Không thể tìm mã học viên theo tên: " + e.getMessage());
			return null;
		}
	}
}