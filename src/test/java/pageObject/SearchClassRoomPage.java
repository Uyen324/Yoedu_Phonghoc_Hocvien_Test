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

public class SearchClassRoomPage {
	WebDriver driver;
	CommonFunctions commonFunction = new CommonFunctions();

	// Locator cho ô tìm kiếm
	By searchInput = By.xpath("//input[@placeholder='Tìm kiếm ...']");

	// Locator cho các dòng kết quả
	By resultRows = By.cssSelector("tbody tr");

	// Clear button trong ô tìm kiếm (nếu có)
	By clearSearchBtn = By.xpath("//input[@placeholder='Tìm kiếm ...']/following-sibling::button//*[name()='svg' and @data-testid='ClearIcon']");

	public SearchClassRoomPage(WebDriver driver) {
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
				if (cells.size() >= 3) {
					Map<String, String> classroom = new HashMap<>();
					classroom.put("code", cells.get(1).getText().trim());
					classroom.put("name", cells.get(2).getText().trim());
					classroom.put("description", cells.get(3).getText().trim());
					results.add(classroom);

					System.out.println("- Mã: " + classroom.get("code"));
					System.out.println("  Tên: " + classroom.get("name"));
					System.out.println("  Diễn giải: " + classroom.get("description"));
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

			System.out.println("\n====Kết Quả Tìm Kiếm====");
			System.out.println("Từ khóa: " + searchContent);

			if (rows.isEmpty()) {
				System.out.println("Thông báo: Không tìm thấy phòng học nào!");
			} else {
				System.out.println("Tìm thấy " + rows.size() + " kết quả:");
				for (WebElement row : rows) {
					List<WebElement> cells = row.findElements(By.tagName("td"));
					if (cells.size() >= 3) {
						System.out.println("- Mã: " + cells.get(1).getText());
						System.out.println("  Tên: " + cells.get(2).getText());
						System.out.println("---");
					}
				}
			}

		} catch (Exception e) {
			Assert.fail("Lỗi: " + e.getMessage());
		}
	}
}