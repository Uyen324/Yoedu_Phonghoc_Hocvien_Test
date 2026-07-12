package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class ClassroomPage extends BasePage {

    // Locators for creation and general classroom elements
    private final By btnCreateNew = By.cssSelector("[data-testid='AddCircleOutlineIcon']");
    private final By inputCode = By.xpath("//label[starts-with(text(),'M')]/following::input[1]");
    private final By inputName = By.xpath("//label[starts-with(text(),'T') and string-length(text()) < 5]/following::input[1]");
    private final By inputDescription = By.xpath("//label[starts-with(text(),'D')]/following::input[1]");
    private final By inputMaxStudents = By.xpath("//label[starts-with(text(),'S')]/following::input[1]");
    private final By inputFacility = By.xpath("//label[starts-with(text(),'C')]/following::input[1]");
    private final By inputStatus = By.xpath("//label[starts-with(text(),'T') and string-length(text()) > 5]/following::input[1]");
    private final By inputImage = By.xpath("//input[@type='file']");
    private final By btnSubmit = By.xpath("//button[normalize-space()='Lưu']");
    private final By btnBack = By.cssSelector("[data-testid='KeyboardBackspaceIcon']");
    private final By allErrorMessages = By.xpath("//p[contains(@class,'MuiFormHelperText-root') and contains(@class,'Mui-error')]");

    // Locators for search
    private final By searchInput = By.xpath("//input[@placeholder='Tìm kiếm ...']");
    private final By resultRows = By.cssSelector("tbody tr");
    private final By clearSearchBtn = By.xpath("//input[@placeholder='Tìm kiếm ...']/following-sibling::button//*[name()='svg' and @data-testid='ClearIcon']");

    private String currentClassCode;

    // Class level locators
    private final By firstRowCode = By.cssSelector("tbody tr td:nth-child(2)");
    private final By btnXem = By.xpath("//li[@role='menuitem'][.//span[normalize-space()='Xem']]");
    private final By btnSua = By.xpath("//li[@role='menuitem'][.//span[normalize-space()='Sửa']]");
    private final By btnXoa = By.xpath("//li[@role='menuitem'][.//span[starts-with(normalize-space(),'X') and not(contains(normalize-space(),'e'))]]");
    private final By detailCodeField = By.xpath("//label[starts-with(text(), 'M')]/following-sibling::div//input");
    private final By detailNameField = By.xpath("//label[starts-with(text(), 'T') and string-length(text()) < 5]/following-sibling::div//input");
    private final By detailDescriptionField = By.xpath("//label[starts-with(text(), 'D')]/following-sibling::div//input");
    private final By detailMaxStudentsField = By.xpath("//label[starts-with(text(), 'S')]/following-sibling::div//input");
    private final By detailFacilityField = By.xpath("//label[starts-with(text(), 'C')]/following-sibling::div//input");
    private final By detailStatusField = By.xpath("//label[starts-with(text(), 'T') and string-length(text()) > 5]/following-sibling::div//input");
    private final By dialogCloseBtn = By.xpath("//div[@role='dialog']//button[not(contains(@class,'Error') or contains(@class,'error'))]");
    private final By dialogConfirmBtn = By.xpath("//div[@role='dialog']//button[contains(@class,'Error') or contains(@class,'error')]");
    private final By dialogBox = By.xpath("//div[@role='dialog']");
    private final By menuItem = By.xpath("//li[contains(@class,'MuiMenuItem-root') or @role='menuitem']");

    public ClassroomPage(WebDriver driver) {
        super(driver);
    }

    // Classroom Code Utilities
    public String generateRandomClassCode() {
        Random random = new Random();
        int randomNumber = 1000 + random.nextInt(9000);
        String generatedCode = "PHONG_AUTO_" + randomNumber;
        System.out.println("Đã sinh mã phòng học tự động: " + generatedCode);
        return generatedCode;
    }

    public String getTargetClassCode() {
        try {
            if (driver.findElements(firstRowCode).size() > 0) {
                String code = driver.findElement(firstRowCode).getText().trim();
                if (!code.isEmpty()) {
                    System.out.println("Đã tự động xác định mã phòng học mục tiêu từ bảng: " + code);
                    return code;
                }
            }
        } catch (Exception e) {
            System.out.println("Không thể đọc mã phòng học từ bảng: " + e.getMessage());
        }
        System.out.println("Sử dụng mã phòng học fallback: PHONG_AUTO_001");
        return "PHONG_AUTO_001";
    }

    public String readExistingCodeFromTable() {
        try {
            if (driver.findElements(firstRowCode).size() > 0) {
                String code = driver.findElement(firstRowCode).getText().trim();
                if (!code.isEmpty()) {
                    return code;
                }
            }
        } catch (Exception e) {
            System.out.println("Không thể đọc mã phòng học: " + e.getMessage());
        }
        return "PHONG_AUTO_001";
    }

    // Classroom Form Actions
    public void clickCreateNewButton() {
        try {
            clickJS(btnCreateNew);
            waitVisible(inputCode);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Tạo mới: " + e.getMessage(), e);
        }
    }

    public void enterClassroomInfo(String code, String name, String description,
                                   String maxStudents, String facility, String status) {
        try {
            String finalCode = code;
            if (code != null && code.equals("__NO_CHANGE__")) {
                System.out.println("Mã phòng học ở trạng thái readonly/disabled hoặc không đổi, bỏ qua nhập");
            } else {
                WebElement codeEl = driver.findElement(inputCode);
                boolean isEditable = codeEl.isEnabled() && codeEl.getAttribute("readonly") == null;

                if (isEditable) {
                    if (code == null || (code.trim().isEmpty() && !code.equals("__EMPTY__"))) {
                        finalCode = generateRandomClassCode();
                    } else if (code.equals("__EMPTY__")) {
                        finalCode = "";
                    }

                    if (finalCode.isEmpty()) {
                        codeEl.clear();
                    } else {
                        type(inputCode, finalCode);
                    }
                } else {
                    System.out.println("Mã phòng học ở trạng thái readonly/disabled, bỏ qua nhập");
                }
            }

            // Input Name
            if (name != null && !name.trim().isEmpty()) {
                type(inputName, name);
            } else {
                System.out.println("Tên để trống");
            }

            // Input Description
            if (description != null && !description.trim().isEmpty()) {
                type(inputDescription, description);
            }

            // Input Max Students
            if (maxStudents != null && !maxStudents.trim().isEmpty()) {
                type(inputMaxStudents, maxStudents);
            }

            // Select Facility
            if (facility != null && !facility.trim().isEmpty()) {
                click(inputFacility);
                By option = By.xpath("//li[normalize-space()='" + facility + "' or contains(text(), '" + facility + "')]");
                waitVisible(option);
                clickJS(option);
                try {
                    wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(option));
                } catch (Exception ignored) {}
            }

            // Select Status
            if (status != null && !status.trim().isEmpty()) {
                click(inputStatus);
                By option = By.xpath("//li[normalize-space()='" + status + "' or contains(text(), '" + status + "')]");
                waitVisible(option);
                clickJS(option);
                try {
                    wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(option));
                } catch (Exception ignored) {}
            }

            // Upload image
            String imagePath = System.getProperty("user.dir") + File.separator + "image" + File.separator + "test.png";
            uploadImage(imagePath);

        } catch (Exception e) {
            throw new RuntimeException("Không thể nhập thông tin phòng học: " + e.getMessage(), e);
        }
    }

    public void uploadImage(String imagePath) {
        try {
            waitPresence(inputImage);
            driver.findElement(inputImage).sendKeys(imagePath);
            wait.until(d -> !d.findElement(inputImage).getAttribute("value").isEmpty());
        } catch (Exception e) {
            throw new RuntimeException("Không thể upload ảnh: " + e.getMessage(), e);
        }
    }

    public void clickSaveButton() {
        try {
            click(btnSubmit);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Lưu: " + e.getMessage(), e);
        }
    }

    public void clickBackButton() {
        try {
            click(btnBack);
            waitVisible(searchInput);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Back: " + e.getMessage(), e);
        }
    }

    // Validation Methods
    public List<String> getAllErrorMessages() {
        List<String> errorMessages = new ArrayList<>();
        try {
            waitVisible(allErrorMessages);
            List<WebElement> errorElements = driver.findElements(allErrorMessages);
            for (WebElement element : errorElements) {
                String message = element.getText().trim();
                if (!message.isEmpty()) {
                    errorMessages.add(message);
                }
            }
        } catch (Exception e) {
            System.out.println("Không thể lấy error message: " + e.getMessage());
        }
        return errorMessages;
    }

    public boolean isErrorMessageDisplayed() {
        try {
            List<WebElement> errors = driver.findElements(allErrorMessages);
            boolean hasError = false;
            for (WebElement err : errors) {
                if (err.isDisplayed()) {
                    String msg = err.getText().trim();
                    if (!msg.isEmpty()) {
                        System.out.println("PHÁT HIỆN LỖI TRÊN FORM PHÒNG HỌC: " + msg);
                        hasError = true;
                    }
                }
            }
            if (hasError) {
                try {
                    org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
                    java.io.File source = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
                    java.io.File dest = new java.io.File(System.getProperty("user.dir") + File.separator + "target" + File.separator + "screenshots" + File.separator + "classroom_form_error_" + System.currentTimeMillis() + ".png");
                    if (!dest.getParentFile().exists()) {
                        dest.getParentFile().mkdirs();
                    }
                    org.apache.commons.io.FileUtils.copyFile(source, dest);
                    System.out.println("Đã lưu ảnh chụp lỗi form phòng học tại: " + dest.getAbsolutePath());
                } catch (Exception screenshotEx) {
                    System.out.println("Không thể chụp ảnh lỗi: " + screenshotEx.getMessage());
                }
            }
            return hasError;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickSearchBar() {
        try {
            clickJS(searchInput);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click vào ô tìm kiếm: " + e.getMessage(), e);
        }
    }

    public void clearSearchInput() {
        try {
            waitVisible(searchInput);
            WebElement searchElement = driver.findElement(searchInput);
            String val = searchElement.getAttribute("value");
            if (val != null && !val.isEmpty()) {
                searchElement.sendKeys(org.openqa.selenium.Keys.CONTROL + "a");
                searchElement.sendKeys(org.openqa.selenium.Keys.DELETE);
                searchElement.sendKeys(org.openqa.selenium.Keys.ENTER);
            }
            if (isElementPresent(clearSearchBtn)) {
                try {
                    click(clearSearchBtn);
                    wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(clearSearchBtn));
                } catch (Exception ignored) {}
            }
        } catch (Exception e) {
            System.out.println("Không thể xóa ô tìm kiếm: " + e.getMessage());
        }
    }

    public void enterSearchContent(String searchContent) {
        try {
            waitVisible(searchInput);
            WebElement searchElement = driver.findElement(searchInput);
            searchElement.sendKeys(searchContent);
            searchElement.sendKeys(org.openqa.selenium.Keys.ENTER);
        } catch (Exception e) {
            throw new RuntimeException("Không thể nhập nội dung tìm kiếm: " + e.getMessage(), e);
        }
    }

    public void waitForTableToLoad() {
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(3))
                .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(resultRows));
        } catch (org.openqa.selenium.TimeoutException e) {
            try {
                WebElement tbody = driver.findElement(By.cssSelector("tbody"));
                if (tbody.isDisplayed()) {
                    System.out.println("Bảng hiển thị rỗng (0 kết quả) - OK");
                    return;
                }
            } catch (Exception ignored) {}
        }
    }

    public List<Map<String, String>> getSearchResults() {
        for (int attempt = 0; attempt < 3; attempt++) {
            List<Map<String, String>> results = new ArrayList<>();
            try {
                try {
                    if (isElementPresent(resultRows)) {
                        WebElement firstRow = driver.findElement(resultRows);
                        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofMillis(1000))
                            .until(org.openqa.selenium.support.ui.ExpectedConditions.stalenessOf(firstRow));
                    }
                } catch (Exception ignored) {
                }
                waitForTableToLoad();
                List<WebElement> rows = driver.findElements(resultRows);
                for (WebElement row : rows) {
                    List<WebElement> cells = row.findElements(By.tagName("td"));
                    if (cells.size() >= 3) {
                        Map<String, String> classroom = new HashMap<>();
                        classroom.put("code", cells.get(1).getText().trim());
                        classroom.put("name", cells.get(2).getText().trim());
                        classroom.put("description", cells.get(3).getText().trim());
                        results.add(classroom);
                    }
                }
                return results;
            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("Cảnh báo: stale element khi lấy kết quả tìm kiếm phòng học, thử lại lần " + (attempt + 1));
            } catch (Exception e) {
                throw new RuntimeException("Lỗi khi lấy kết quả tìm kiếm: " + e.getMessage(), e);
            }
        }
        throw new RuntimeException("Lỗi khi lấy kết quả tìm kiếm phòng học: Thử lại 3 lần thất bại do stale element!");
    }

    public List<Map<String, String>> searchAndGetResults(String searchContent) {
        waitForTableToLoad();
        clearSearchInput();
        clickSearchBar();
        enterSearchContent(searchContent);
        return getSearchResults();
    }

    // Detail/Edit/Delete Page Actions
    public void findClassByCode(String classCode) {
        this.currentClassCode = classCode;
        By row = By.xpath("//td/div[text()='" + classCode + "']");
        waitVisible(row);
        System.out.println("Đã tìm thấy: " + classCode);
    }

    public void clickMenu3Dot() {
        if (currentClassCode == null || currentClassCode.isEmpty()) {
            currentClassCode = getTargetClassCode();
        }
        By menuBtn = By.xpath(
                "//td/div[text()='" + currentClassCode + "']/parent::td/following-sibling::td//*[name()='svg' and @data-testid='MoreHorizIcon']/parent::*"
        );
        click(menuBtn);
        waitVisible(menuItem);
    }

    public void clickXem() {
        try {
            click(btnXem);
            waitVisible(btnBack);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click Xem: " + e.getMessage(), e);
        }
    }

    public void clickSua() {
        try {
            click(btnSua);
            waitVisible(btnSubmit);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click Sửa: " + e.getMessage(), e);
        }
    }

    public Map<String, String> getClassroomDetails() {
        Map<String, String> details = new HashMap<>();
        try {
            waitVisible(detailCodeField);
            wait.until(d -> !d.findElement(detailCodeField).getAttribute("value").trim().isEmpty());

            String codeValue = driver.findElement(detailCodeField).getAttribute("value");
            details.put("code", codeValue);

            String nameValue = driver.findElement(detailNameField).getAttribute("value");
            details.put("name", nameValue);

            String descriptionValue = driver.findElement(detailDescriptionField).getAttribute("value");
            details.put("description", descriptionValue);

            String maxStudentsValue = driver.findElement(detailMaxStudentsField).getAttribute("value");
            details.put("maxStudents", maxStudentsValue);

            String facilityValue = driver.findElement(detailFacilityField).getAttribute("value");
            details.put("facility", facilityValue);

            String statusValue = driver.findElement(detailStatusField).getAttribute("value");
            details.put("status", statusValue);

            return details;
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi lấy chi tiết phòng học: " + e.getMessage(), e);
        }
    }

    public void clickXoa() {
        try {
            click(btnXoa);
            waitVisible(dialogBox);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click Xoa: " + e.getMessage(), e);
        }
    }

    public void clickDong() {
        try {
            waitVisible(dialogCloseBtn);
            click(dialogCloseBtn);
            try {
                wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(dialogBox));
            } catch (Exception ignored) {}
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Đóng: " + e.getMessage(), e);
        }
    }

    public void xacNhanXoa() {
        try {
            waitVisible(dialogConfirmBtn);
            click(dialogConfirmBtn);
            try {
                wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(dialogBox));
            } catch (Exception ignored) {}
        } catch (Exception e) {
            throw new RuntimeException("Không thể xác nhận xóa: " + e.getMessage(), e);
        }
    }

    public void toggleStatus(String targetCode) {
        try {
            By toggleBtn = By.xpath("//td/div[text()='" + targetCode + "']/ancestor::tr//input[@type='checkbox']");
            clickJS(toggleBtn);
        } catch (Exception e) {
            throw new RuntimeException("Không thể toggle trạng thái phòng học '" + targetCode + "': " + e.getMessage(), e);
        }
    }

    public boolean isClassroomStatusChecked(String targetCode) {
        try {
            By toggleInput = By.xpath("//td/div[text()='" + targetCode + "']/ancestor::tr//input[@type='checkbox']");
            waitPresence(toggleInput);
            return driver.findElement(toggleInput).isSelected();
        } catch (Exception e) {
            throw new RuntimeException("Không thể kiểm tra trạng thái checkbox phòng học: " + e.getMessage(), e);
        }
    }

    public void reloadPage() {
        try {
            driver.navigate().refresh();
            waitVisible(searchInput);
        } catch (Exception e) {
            System.out.println("Cảnh báo: Không thể reload trang - " + e.getMessage());
        }
    }

    public boolean checkExistsInCurrentPage(String classCode) {
        List<WebElement> rows = driver.findElements(resultRows);
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 2) {
                String code = cells.get(1).getText().trim();
                if (code.equals(classCode)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean classroomExistsWithReload(String classCode, boolean shouldExist) {
        boolean exists = !shouldExist;
        for (int attempt = 0; attempt < 3; attempt++) {
            reloadPage();
            waitForTableToLoad();
            exists = checkExistsInCurrentPage(classCode);
            if (exists == shouldExist) {
                break;
            }
            System.out.println("Kiểm tra sự tồn tại của phòng học " + classCode + " chưa khớp mong muốn (" + shouldExist + "), thử lại... Lần thử: " + (attempt + 1));
        }
        return exists;
    }

    public void waitForRedirectToList() {
        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlMatches(".*/rooms(\\?.*)?$"));
            waitVisible(searchInput);
        } catch (Exception e) {
            clickBackButton();
        }
    }

    public Map<String, String> getRowDataFromTable(String code) {
        // Wait for URL redirect to rooms list page (excludes /create)
        org.openqa.selenium.support.ui.WebDriverWait pageWait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15));
        pageWait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlMatches(".*/rooms(\\?.*)?$"));
        
        waitVisible(searchInput);
        waitClickable(searchInput);

        for (int attempt = 0; attempt < 3; attempt++) {
            searchAndGetResults(code);
            List<WebElement> rows = driver.findElements(resultRows);
            
            if (rows.isEmpty()) {
                clearSearchInput();
                waitForTableToLoad();
                rows = driver.findElements(resultRows);
            }
            
            for (int i = 0; i < rows.size(); i++) {
                List<WebElement> cells = rows.get(i).findElements(By.tagName("td"));
                if (cells.size() >= 3) {
                    String actualCode = cells.get(1).getText().trim();
                    if (actualCode.equals(code)) {
                        Map<String, String> data = new HashMap<>();
                        data.put("code", actualCode);
                        data.put("name", cells.get(2).getText().trim());
                        return data;
                    }
                }
            }
            reloadPage();
        }
        return null;
    }

    public boolean isOnClassroomsListPage() {
        try {
            return driver.getCurrentUrl().contains("/rooms");
        } catch (Exception e) {
            return false;
        }
    }

    public void cleanupDuplicateClassroom(String classroomCode) {
        try {
            searchAndGetResults(classroomCode);
            clickMenu3Dot();
            clickXoa();
            xacNhanXoa();
            clearSearchInput();
        } catch (Exception e) {
            System.out.println("Cảnh báo: Không thể dọn dẹp phòng trùng lặp - " + e.getMessage());
        }
    }
}
