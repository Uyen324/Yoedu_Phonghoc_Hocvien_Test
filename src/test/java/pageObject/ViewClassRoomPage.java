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

public class ViewClassRoomPage {
	WebDriver driver;
	CommonFunctions commonFunction = new CommonFunctions();
	int timeOut = Integer.parseInt(System.getProperty("objectTimeout"));

	// Static list để lưu dữ liệu GUI cho việc so sánh với API
	private static List<Map<String, String>> guiClassRooms = new ArrayList<>();

	public ViewClassRoomPage(WebDriver driver) {
		this.driver = driver;
	}

	// Getter để lấy dữ liệu GUI cho các step khác
	public static List<Map<String, String>> getGuiClassRooms() {
		return guiClassRooms;
	}

	// Hàm Lấy và In thông tin
	public void inDanhSachPhongHoc() {
		try {
			// Clear dữ liệu cũ
			guiClassRooms.clear();

			// Chờ bảng dữ liệu load
			commonFunction.waitUntilElementLocated(driver, By.cssSelector("tbody tr"), timeOut);
			Thread.sleep(2000);

			// Tìm tất cả dòng trong bảng (bỏ qua dòng tiêu đề)
			List<WebElement> rows = driver.findElements(By.cssSelector("tbody tr"));

			System.out.println("\n=== Danh Sách Phòng Học ===");
			System.out.println("Tổng số: " + rows.size() + " phòng\n");

			if (rows.isEmpty()) {
				System.out.println("Không có dữ liệu phòng học nào!");
			}

			int stt = 1;
			for (WebElement row : rows) {
				List<WebElement> cells = row.findElements(By.tagName("td"));

				if (cells.size() >= 4) {
					String ma = cells.get(1).getText();        // Cột Mã
					String ten = cells.get(2).getText();       // Cột Tên
					String dienGiai = cells.get(3).getText();  // Cột Diễn giải

					// Lưu dữ liệu vào list để so sánh với API
					Map<String, String> classroomData = new HashMap<>();
					classroomData.put("code", ma);
					classroomData.put("name", ten);
					classroomData.put("description", dienGiai);
					guiClassRooms.add(classroomData);

					System.out.println(stt + ". Mã: " + ma);
					System.out.println("   Tên: " + ten);
					System.out.println("   Diễn giải: " + dienGiai);
					System.out.println("---");
					stt++;
				}
			}

			System.out.println("Đã lưu " + guiClassRooms.size() + " phòng học vào bộ nhớ để so sánh");
			System.out.println("========\n");

		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
			Assert.fail("Không thể lấy danh sách phòng học: " + e.getMessage());
		}
	}

	// Verify có dữ liệu được hiển thị trên trang hay không
	public void verifyDataDisplayedWithAssert() {
		try {
			// Chờ bảng dữ liệu load
			commonFunction.waitUntilElementLocated(driver, By.cssSelector("tbody tr"), timeOut);
			Thread.sleep(2000);

			List<WebElement> rows = driver.findElements(By.cssSelector("tbody tr"));

			Assert.assertFalse("Không có dữ liệu phòng học nào được hiển thị trên trang!", rows.isEmpty());

			System.out.println("Verify thành công: Có " + rows.size() + " dòng dữ liệu được hiển thị.");

		} catch (Exception e) {
			Assert.fail("Lỗi khi verify dữ liệu: " + e.getMessage());
		}
	}
}