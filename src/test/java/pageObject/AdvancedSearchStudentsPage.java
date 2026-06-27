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

public class AdvancedSearchStudentsPage {
	WebDriver driver;
	CommonFunctions commonFunction = new CommonFunctions();
	int timeOut = Integer.parseInt(System.getProperty("objectTimeout"));

	// ==================== LOCATORS ====================

	// Icon Tìm kiếm nâng cao (FilterAltIcon)
	By advancedSearchIcon = By.cssSelector("[data-testid='FilterAltIcon']");

	// Ô nhập liệu tìm kiếm theo người giới thiệu
	By referrerPhoneInput = By.xpath("//input[@placeholder='Tìm kiếm theo người giới thiệu ...']");

	// Nút Tìm kiếm
	By searchButton = By.xpath("//div[contains(@class,'MuiDrawer-paper')]//button[contains(normalize-space(),'ki')]");

	// Nút Hủy
	By cancelButton = By.xpath("//div[contains(@class,'MuiDrawer-paper')]//button[starts-with(normalize-space(),'H')]");

	// Nút Xóa bộ lọc
	By clearFilterButton = By.xpath("//div[contains(@class,'MuiDrawer-paper')]//button[contains(normalize-space(),'o') and contains(normalize-space(),'l')]");

	// ===== THÊM LOCATOR CHO TRƯỜNG HỢP KHÔNG CÓ KẾT QUẢ =====
	By noResultMessage = By.xpath("//*[contains(text(), 'Không tìm thấy') or contains(text(), 'No results')]");

	// Kết quả tìm kiếm - bảng dữ liệu
	By resultRows = By.cssSelector("tbody tr");

	// ==================== CONSTRUCTOR ====================

	public AdvancedSearchStudentsPage(WebDriver driver) {
		this.driver = driver;
	}

	// ==================== PHƯƠNG THỨC CHÍNH ====================

	public void clickAdvancedSearchIcon() {
		try {
			commonFunction.waitUntilElementLocated(driver, advancedSearchIcon, timeOut);
			driver.findElement(advancedSearchIcon).click();
			Thread.sleep(2000);
			// System.out.println("Đã click vào icon Tìm kiếm nâng cao");
		} catch (Exception e) {
			Assert.fail("Không thể click icon tìm kiếm nâng cao: " + e.getMessage());
		}
	}

	public void clickAdvancedSearchBar() {
		try {
			Thread.sleep(2000);
			WebElement inputElement = driver.findElement(referrerPhoneInput);
			inputElement.click();
			Thread.sleep(2000);
			// System.out.println("Đã click vào ô tìm kiếm nâng cao");
		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
			Assert.fail("Không thể click vào ô tìm kiếm nâng cao. Lỗi: " + e.getMessage());
		}
	}

	public void enterSearchContent(String content) {
		try {
			WebElement inputElement = driver.findElement(referrerPhoneInput);
			inputElement.clear();
			inputElement.sendKeys(content);
			Thread.sleep(1000);
			inputElement.sendKeys(org.openqa.selenium.Keys.ENTER);
			Thread.sleep(2000);
			// System.out.println("Đã nhập nội dung tìm kiếm: " + content);
		} catch (Exception e) {
			Assert.fail("Không thể nhập nội dung tìm kiếm: " + e.getMessage());
		}
	}

	public void clickSearchButton() {
		try {
			commonFunction.waitUntilElementLocated(driver, searchButton, timeOut);
			driver.findElement(searchButton).click();
			Thread.sleep(3000);
			// System.out.println("Đã click nút Tìm kiếm");
		} catch (Exception e) {
			Assert.fail("Không thể click nút Tìm kiếm: " + e.getMessage());
		}
	}

	public void clickCancelButton() {
		try {
			commonFunction.waitUntilElementLocated(driver, cancelButton, timeOut);
			driver.findElement(cancelButton).click();
			Thread.sleep(2000);
			// System.out.println("Đã click nút Hủy - Đóng form tìm kiếm nâng cao");
		} catch (Exception e) {
			Assert.fail("Không thể click nút Hủy: " + e.getMessage());
		}
	}

	public void clickClearFilterButton() {
		try {
			commonFunction.waitUntilElementLocated(driver, clearFilterButton, timeOut);
			driver.findElement(clearFilterButton).click();
			Thread.sleep(3000);
			// System.out.println("Đã click nút Xóa bộ lọc - Reset filters");
		} catch (Exception e) {
			Assert.fail("Không thể click nút Xóa bộ lọc: " + e.getMessage());
		}
	}

	// ==================== GET SEARCH RESULTS (HANDLES NO RESULT CASE) ====================

	/**
	 * Lấy kết quả tìm kiếm từ GUI
	 * Xử lý cả 2 trường hợp: CÓ kết quả và KHÔNG có kết quả
	 */
	public List<Map<String, String>> getSearchResults() {
		List<Map<String, String>> results = new ArrayList<>();
		try {
			// Chờ và kiểm tra kết quả load (tối đa 10s)
			List<WebElement> noResultMessages = new ArrayList<>();
			List<WebElement> rows = new ArrayList<>();
			for (int i = 0; i < 5; i++) {
				noResultMessages = driver.findElements(noResultMessage);
				if (!noResultMessages.isEmpty()) {
					return results; // Trả về danh sách rỗng nếu có thông báo không tìm thấy
				}
				rows = driver.findElements(resultRows);
				if (!rows.isEmpty()) {
					break;
				}
				Thread.sleep(2000);
			}

			if (rows.isEmpty()) {
				// System.out.println("⚠️ Không tìm thấy kết quả nào!");
				return results;
			}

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

					// System.out.println("---");
					// System.out.println("Mã HV: " + hocVien.get("code"));
					// System.out.println("Tên HV: " + hocVien.get("name"));
					// System.out.println("Tên PH: " + hocVien.get("parentName"));
					// System.out.println("SĐT PH: " + hocVien.get("parentPhone"));
				}
			}

		} catch (Exception e) {
			// Nếu có lỗi, coi như không có kết quả
			// System.out.println("\n===== Kết Quả Tìm Kiếm Nâng Cao GUI =====");
			// System.out.println("⚠️ Không tìm thấy kết quả nào!");
		}
		return results;
	}

	/**
	 * Lấy tất cả dữ liệu học viên từ GUI (toàn bộ danh sách)
	 */
	public List<Map<String, String>> getAllStudentsFromTable() {
		List<Map<String, String>> results = new ArrayList<>();
		try {
			Thread.sleep(3000);

			List<WebElement> rows = driver.findElements(resultRows);

			// System.out.println("\n===== Toàn Bộ Danh Sách Học Viên GUI =====");
			// System.out.println("Tổng số: " + rows.size() + " học viên");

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

		} catch (Exception e) {
			// System.out.println("Không thể lấy toàn bộ danh sách: " + e.getMessage());
		}
		return results;
	}
}