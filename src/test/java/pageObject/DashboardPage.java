package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    // Locators
    private final By menuIcon = By.cssSelector("[data-testid='MenuIcon']");
    private final By duLieuNenMenu = By.xpath("//*[contains(text(),'Dữ liệu nền')]");
    private final By phongHocMenu = By.xpath("//*[contains(text(),'Phòng học')]");
    private final By quanLyHocVienMenu = By.xpath("//*[contains(text(),'Quản lý học viên')]");
    private final By hocVienMenu = By.xpath("//*[contains(text(),'Học viên')]");
    private final By searchInput = By.xpath("//input[@placeholder='Tìm kiếm ...']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void clickMenuIcon() {
        try {
            click(menuIcon);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click menu icon: " + e.getMessage(), e);
        }
    }

    public void navigateToClassroomPage() {
        String baseUrl = System.getProperty("baseUrl");
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = "https://management.yoedu.vn";
        }
        navigateTo(baseUrl + "/rooms");
        waitVisible(searchInput);
    }

    public void navigateToStudentsPage() {
        String baseUrl = System.getProperty("baseUrl");
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = "https://management.yoedu.vn";
        }
        navigateTo(baseUrl + "/students");
        waitVisible(searchInput);
    }

    public void selectPhongHocFromDuLieuNen() {
        try {
            click(duLieuNenMenu);
            click(phongHocMenu);
        } catch (Exception e) {
            throw new RuntimeException("Không thể chọn Dữ liệu nền -> Phòng học: " + e.getMessage(), e);
        }
    }

    public void selectHocVienFromQuanLyHocVien() {
        try {
            click(quanLyHocVienMenu);
            click(hocVienMenu);
        } catch (Exception e) {
            throw new RuntimeException("Không thể chọn Quản lý học viên -> Học viên: " + e.getMessage(), e);
        }
    }
}
