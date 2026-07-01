package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class DashboardPage extends BasePage {

    // Locators
    private final By menuIcon = By.cssSelector("[data-testid='MenuIcon']");
    private final By duLieuNenMenu = By.xpath("//*[contains(text(),'Dữ liệu nền')]");
    private final By phongHocMenu = By.xpath("//*[contains(text(),'Phòng học')]");
    private final By quanLyHocVienMenu = By.xpath("//*[contains(text(),'Quản lý học viên')]");
    private final By hocVienMenu = By.xpath("//*[contains(text(),'Học viên')]");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void clickMenuIcon() {
        try {
            click(menuIcon);
            Thread.sleep(2000);
        } catch (Exception e) {
            Assert.fail("Không thể click menu icon: " + e.getMessage());
        }
    }

    public void navigateToClassroomPage() {
        String baseUrl = System.getProperty("baseUrl");
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = "https://management.yoedu.vn";
        }
        driver.get(baseUrl + "/rooms");
        try {
            Thread.sleep(3000);
        } catch (Exception e) {}
    }

    public void navigateToStudentsPage() {
        String baseUrl = System.getProperty("baseUrl");
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = "https://management.yoedu.vn";
        }
        driver.get(baseUrl + "/students");
        try {
            Thread.sleep(3000);
        } catch (Exception e) {}
    }

    public void selectPhongHocFromDuLieuNen() {
        try {
            click(duLieuNenMenu);
            Thread.sleep(2000);
            click(phongHocMenu);
            Thread.sleep(2000);
        } catch (Exception e) {
            Assert.fail("Không thể chọn Dữ liệu nền -> Phòng học: " + e.getMessage());
        }
    }

    public void selectHocVienFromQuanLyHocVien() {
        try {
            click(quanLyHocVienMenu);
            Thread.sleep(2000);
            click(hocVienMenu);
            Thread.sleep(2000);
        } catch (Exception e) {
            Assert.fail("Không thể chọn Quản lý học viên -> Học viên: " + e.getMessage());
        }
    }
}
