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

public class SearchStudentsPage {
	WebDriver driver;
	CommonFunctions commonFunction = new CommonFunctions();

	// Locator cho ô tìm kiếm
	By searchInput = By.xpath("//input[@placeholder='Tìm kiếm ...']");

	// Locator cho các dòng kết quả
	By resultRows = By.cssSelector("tbody tr");

	// Clear button trong ô tìm kiếm (nếu có)
	By clearSearchBtn = By.xpath("//input[@placeholder='Tìm kiếm ...']/following-sibling::button//*[name()='svg' and @data-testid='ClearIcon']");

	public SearchStudentsPage(WebDriver driver) {
		this.driver = driver;
	}

	// Click vào ô tìm kiếm
	public void clickSearchBar() {
		try {
			WebElement searchElement = driver.findElement(searchInput);
			searchElement.click();
			Thread.sleep(500);
			System.out.println("Đã click vào ô tìm kiếm");
		} catch (Exception e) {
			Assert.fail("Không thể click vào ô tìm kiếm: " + e.getMessage());
		}
	}

	// Xóa nội dung ô tìm kiếm
	public void clearSearchInput() {
		try {
			WebElement searchElement = driver.findElement(searchInput);
			// Select all and delete to trigger React events properly
			searchElement.sendKeys(org.openqa.selenium.Keys.CONTROL + "a");
			searchElement.sendKeys(org.openqa.selenium.Keys.BACK_SPACE);
			Thread.sleep(500);
			// Also click clear button if still present
			if (driver.findElements(clearSearchBtn).size() > 0) {
				driver.findElement(clearSearchBtn).click();
				Thread.sleep(500);
			}
			System.out.println("Đã xóa nội dung ô tìm kiếm");
		} catch (Exception e) {
			System.out.println("Không thể xóa ô tìm kiếm: " + e.getMessage());
		}
	}

	// Nhập nội dung tìm kiếm
	public void enterSearchContent(String searchContent) {
		try {
			WebElement searchElement = driver.findElement(searchInput);
			searchElement.sendKeys(searchContent);
			Thread.sleep(1000);
			searchElement.sendKeys(org.openqa.selenium.Keys.ENTER);
			Thread.sleep(2000);
			System.out.println("Đã nhập nội dung tìm kiếm: " + searchContent);
		} catch (Exception e) {
			Assert.fail("Không thể nhập nội dung tìm kiếm: " + e.getMessage());
		}
	}

	// Lấy danh sách kết quả tìm kiếm
	public List<Map<String, String>> getSearchResults() {
		List<Map<String, String>> results = new ArrayList<>();
		try {
			Thread.sleep(2000);

			List<WebElement> rows = driver.findElements(resultRows);

			System.out.println("\n==== Kết Quả Tìm Kiếm ====");
			System.out.println("Tổng số kết quả: " + rows.size());

			for (WebElement row : rows) {
				List<WebElement> cells = row.findElements(By.tagName("td"));
				// Cấu trúc bảng: STT | Mã HV | Tên HV | Khối lớp | Tên PH | SĐT PH
				if (cells.size() >= 6) {
					Map<String, String> hocVien = new HashMap<>();
					hocVien.put("code", cells.get(1).getText().trim());        // Mã học viên
					hocVien.put("name", cells.get(2).getText().trim());         // Tên học viên
					hocVien.put("grade", cells.get(3).getText().trim());        // Khối lớp
					hocVien.put("parentName", cells.get(4).getText().trim());   // Tên phụ huynh
					hocVien.put("parentPhone", cells.get(5).getText().trim());  // SĐT phụ huynh
					results.add(hocVien);

					System.out.println("- Mã: " + hocVien.get("code"));
					System.out.println("  Tên: " + hocVien.get("name"));
					System.out.println("  Khối lớp: " + hocVien.get("grade"));
					System.out.println("  Tên PH: " + hocVien.get("parentName"));
					System.out.println("  SĐT PH: " + hocVien.get("parentPhone"));
					System.out.println("---");
				}
			}

		} catch (Exception e) {
			Assert.fail("Lỗi khi lấy kết quả tìm kiếm: " + e.getMessage());
		}
		return results;
	}

	// Tìm kiếm và lấy kết quả (method tổng hợp)
	public List<Map<String, String>> searchAndGetResults(String searchContent) {
		clearSearchInput();
		clickSearchBar();
		enterSearchContent(searchContent);
		return getSearchResults();
	}

	// Method cũ giữ lại để tương thích
	public void searchAndVerify(String searchContent) {
		try {
			WebElement searchElement = driver.findElement(searchInput);
			searchElement.sendKeys(searchContent);

			Thread.sleep(3000);

			List<WebElement> rows = driver.findElements(resultRows);

			System.out.println("\n==== Kết Quả Tìm Kiếm ====");
			System.out.println("Từ khóa: " + searchContent);

			if (rows.isEmpty()) {
				System.out.println("Thông báo: Không tìm thấy học viên nào!");
			} else {
				System.out.println("Tìm thấy " + rows.size() + " kết quả:");
				for (WebElement row : rows) {
					List<WebElement> cells = row.findElements(By.tagName("td"));
					if (cells.size() >= 3) {
						System.out.println("- Mã HV: " + cells.get(1).getText());
						System.out.println("  Tên HV: " + cells.get(2).getText());
						System.out.println("  Tên PH: " + cells.get(3).getText());
						System.out.println("---");
					}
				}
			}

		} catch (Exception e) {
			Assert.fail("Lỗi: " + e.getMessage());
		}
	}
}