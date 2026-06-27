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

public class ViewStudentsPage {
	WebDriver driver;
	CommonFunctions commonFunction = new CommonFunctions();
	int timeOut = Integer.parseInt(System.getProperty("objectTimeout"));

	// Static list để lưu dữ liệu GUI cho việc so sánh với API
	private static List<Map<String, String>> guiHocVien = new ArrayList<>();

	public ViewStudentsPage(WebDriver driver) {
		this.driver = driver;
	}

	// Getter để lấy dữ liệu GUI cho các step khác
	public static List<Map<String, String>> getGuiHocVien() {
		return guiHocVien;
	}

	// Hàm Lấy và In thông tin danh sách học viên
	public void inDanhSachHocVien() {
		try {
			// Clear dữ liệu cũ
			guiHocVien.clear();

			// Chờ bảng dữ liệu load
			commonFunction.waitUntilElementLocated(driver, By.cssSelector("tbody tr"), timeOut);
			Thread.sleep(2000);

			// Tìm tất cả dòng trong bảng (bỏ qua dòng tiêu đề)
			List<WebElement> rows = driver.findElements(By.cssSelector("tbody tr"));

			System.out.println("\n=== Danh Sách Học Viên ===");
			System.out.println("Tổng số: " + rows.size() + " học viên\n");

			if (rows.isEmpty()) {
				System.out.println("Không có dữ liệu học viên nào!");
			}

			int stt = 1;
			for (WebElement row : rows) {
				List<WebElement> cells = row.findElements(By.tagName("td"));

				// Cấu trúc bảng: STT | Mã HV | Tên HV | Khối lớp | Tên PH | SĐT PH
				if (cells.size() >= 6) {
					String maHocVien = cells.get(1).getText().trim();        // Cột Mã học viên
					String tenHocVien = cells.get(2).getText().trim();       // Cột Tên học viên
					String khoiLop = cells.get(3).getText().trim();          // Cột Khối lớp
					String tenPH = cells.get(4).getText().trim();            // Cột Tên phụ huynh
					String sdtPH = cells.get(5).getText().trim();            // Cột SĐT phụ huynh

					// Lưu dữ liệu vào list để so sánh với API
					Map<String, String> hocVienData = new HashMap<>();
					hocVienData.put("code", maHocVien);
					hocVienData.put("name", tenHocVien);
					hocVienData.put("grade", khoiLop);
					hocVienData.put("parentName", tenPH);
					hocVienData.put("parentPhone", sdtPH);
					guiHocVien.add(hocVienData);

					System.out.println(stt + ". Mã: " + maHocVien);
					System.out.println("   Tên: " + tenHocVien);
					System.out.println("   Khối lớp: " + khoiLop);
					System.out.println("   Tên PH: " + tenPH);
					System.out.println("   SĐT PH: " + sdtPH);
					System.out.println("---");
					stt++;
				}
			}

			System.out.println("Đã lưu " + guiHocVien.size() + " học viên vào bộ nhớ để so sánh");

		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
			Assert.fail("Không thể lấy danh sách học viên: " + e.getMessage());
		}
	}

	// Verify có dữ liệu được hiển thị trên trang hay không
	public void verifyDataDisplayedWithAssert() {
		try {
			// Chờ bảng dữ liệu load
			commonFunction.waitUntilElementLocated(driver, By.cssSelector("tbody tr"), timeOut);
			Thread.sleep(2000);

			List<WebElement> rows = driver.findElements(By.cssSelector("tbody tr"));

			Assert.assertFalse("Không có dữ liệu học viên nào được hiển thị trên trang!", rows.isEmpty());

			System.out.println("Verify thành công: Có " + rows.size() + " dòng dữ liệu được hiển thị.");

		} catch (Exception e) {
			Assert.fail("Lỗi khi verify dữ liệu học viên: " + e.getMessage());
		}
	}
}