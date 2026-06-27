package pageObject;

import common.CommonFunctions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReloadStudentsPage {
	WebDriver driver;
	CommonFunctions commonFunction = new CommonFunctions();
	int timeOut = Integer.parseInt(System.getProperty("objectTimeout"));

	// ==================== LOCATORS ====================

	// Nút tải lại trang
	By btnReload = By.cssSelector("button[aria-label='add'] svg[viewBox='0 0 20 20']");

	// Bảng dữ liệu học viên
	By tableRows = By.cssSelector("tbody tr");

	// ==================== CONSTRUCTOR ====================

	public ReloadStudentsPage(WebDriver driver) {
		this.driver = driver;
	}

	// ==================== PHƯƠNG THỨC CHÍNH ====================

	/**
	 * Click vào nút tải lại trang
	 */
	public void clickReloadButton() {
		try {
			commonFunction.waitUntilElementLocated(driver, btnReload, timeOut);
			driver.findElement(btnReload).click();
			Thread.sleep(3000);
			System.out.println("Đã click nút Tải lại trang");
		} catch (Exception e) {
			Assert.fail("Không thể click nút Tải lại trang: " + e.getMessage());
		}
	}

	/**
	 * Lấy N học viên đầu tiên từ bảng trên GUI (trang 1)
	 * @param limit Số lượng học viên cần lấy
	 * @return List<Map<String, String>> danh sách học viên
	 */
	public List<Map<String, String>> getFirstStudentsFromTable(int limit) {
		List<Map<String, String>> results = new ArrayList<>();
		try {
			Thread.sleep(2000);

			List<WebElement> rows = driver.findElements(tableRows);

			System.out.println("=====Lấy " + limit + " Học Viên Đầu Tiên Từ Trang 1=====");
			System.out.println("Tổng số dòng trong bảng: " + rows.size());

			int count = 0;
			for (WebElement row : rows) {
				if (count >= limit) break;

				List<WebElement> cells = row.findElements(By.tagName("td"));
				if (cells.size() >= 6) {
					Map<String, String> hocVien = new HashMap<>();
					hocVien.put("code", cells.get(1).getText().trim());        // Mã học viên
					hocVien.put("name", cells.get(2).getText().trim());         // Tên học viên
					hocVien.put("grade", cells.get(3).getText().trim());        // Khối lớp
					hocVien.put("parentName", cells.get(4).getText().trim());   // Tên phụ huynh
					hocVien.put("parentPhone", cells.get(5).getText().trim());  // SĐT phụ huynh
					results.add(hocVien);
					count++;
				}
			}

			System.out.println("Đã lấy " + results.size() + " học viên từ GUI (trang 1)");

		} catch (Exception e) {
			System.out.println("⚠️ Không thể lấy " + limit + " học viên từ GUI: " + e.getMessage());
		}
		return results;
	}

	/**
	 * Lấy tất cả học viên từ bảng trên GUI (trang hiện tại)
	 */
	public List<Map<String, String>> getAllStudentsFromTable() {
		List<Map<String, String>> results = new ArrayList<>();
		try {
			Thread.sleep(2000);

			List<WebElement> rows = driver.findElements(tableRows);

			System.out.println("=====Lấy Toàn Bộ Danh Sách Học Viên Ở Trang 1=====");
			System.out.println("Tổng số dòng trong bảng: " + rows.size());

			for (WebElement row : rows) {
				List<WebElement> cells = row.findElements(By.tagName("td"));
				if (cells.size() >= 6) {
					Map<String, String> hocVien = new HashMap<>();
					hocVien.put("code", cells.get(1).getText().trim());
					hocVien.put("name", cells.get(2).getText().trim());
					hocVien.put("grade", cells.get(3).getText().trim());
					hocVien.put("parentName", cells.get(4).getText().trim());
					hocVien.put("parentPhone", cells.get(5).getText().trim());
					results.add(hocVien);
				}
			}

			System.out.println("Đã lấy " + results.size() + " học viên từ GUI");

		} catch (Exception e) {
			System.out.println("Không thể lấy danh sách học viên từ GUI: " + e.getMessage());
		}
		return results;
	}
}