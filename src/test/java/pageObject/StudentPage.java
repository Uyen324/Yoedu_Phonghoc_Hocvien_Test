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

public class StudentPage extends BasePage {

    // General & Creation Locators
    private final By btnCreateNew = By.cssSelector("[data-testid='AddCircleOutlineIcon']");
    
    // Parent info locators
    private final By inputParentPhone = By.xpath("//label[contains(text(),'huynh') and contains(text(),'tho')]/following::*[self::input or self::textarea][1]");
    private final By inputPass = By.xpath("//label[starts-with(text(),'M') and contains(text(),'kh')]/following::*[self::input or self::textarea][1]");
    private final By inputParentName = By.xpath("//label[starts-with(text(),'T') and contains(text(),'huynh')]/following::*[self::input or self::textarea][1]");
    private final By inputAddress = By.xpath("//label[contains(text(),'ch') and not(contains(text(),'quan')) and not(contains(text(),'Gh'))]/following::*[self::input or self::textarea][1]");
    private final By inputEmail = By.xpath("//label[contains(text(),'Email')]/following::*[self::input or self::textarea][1]");
    private final By inputParentGender = By.xpath("//div[contains(@class,'MuiSelect-select') and @role='combobox']");
    private final By inputRelationship = By.xpath("//div[@role='combobox' and @aria-labelledby='relationship-input-label']");
    private final By inputOtherRelationship = By.xpath("//label[contains(text(),'quan hệ khác') or contains(text(),'khác')]/following::*[self::input or self::textarea][1]");

    // Student info locators
    private final By inputStudentName = By.xpath("//label[starts-with(text(),'T') and contains(text(),'vi')]/following::*[self::input or self::textarea][1]");
    private final By inputStudentCode = By.xpath("//label[contains(text(),'M') and contains(text(),'vi')]/following::*[self::input or self::textarea][1]");
    private final By inputBirthday = By.xpath("//label[starts-with(text(),'Ng') and contains(text(),'sinh')]/following::*[self::input or self::textarea][1]");
    private final By inputStudentGender = By.xpath("//div[@role='combobox' and @aria-labelledby='gender-input-label']");
    private final By inputStudentPhone = By.xpath("//label[contains(text(),'tho') and contains(text(),'vi')]/following::*[self::input or self::textarea][1]");
    private final By inputDescription = By.xpath("//label[contains(text(),'gi') and contains(text(),'vi')]/following::*[self::input or self::textarea][1]");
    private final By inputCurrentSchool = By.xpath("//label[starts-with(text(),'Tr') and contains(text(),'h')]/following::*[self::input or self::textarea][1]");
    private final By inputGrade = By.xpath("//div[@role='combobox' and @aria-labelledby='grade-input-label']");
    private final By inputNote = By.xpath("//label[starts-with(text(),'Gh') and contains(text(),'ch')]/following::*[self::input or self::textarea][1]");
    private final By inputStatus = By.xpath("//div[@id='status-input-label' and @role='combobox']");
    private final By inputImage = By.xpath("//input[@type='file']");

    // Referral info locators
    private final By inputConsultant = By.xpath("//label[contains(text(),'v') and contains(text(),'t') and contains(text(),'ng')]/following::*[self::input or self::textarea][1]");
    private final By inputReferrerPhone = By.xpath("//label[contains(text(),'gi') and contains(text(),'thi')]/following::*[self::input or self::textarea][1]");

    // Save and Back buttons
    private final By btnSubmit = By.xpath("//button[normalize-space()='Lưu']");
    private final By btnBack = By.cssSelector("[data-testid='KeyboardBackspaceIcon']");
    private final By allErrorMessages = By.xpath("//p[contains(@class,'MuiFormHelperText-root') and contains(@class,'Mui-error')]");

    // Search and filter locators
    private final By searchInput = By.xpath("//input[@placeholder='Tìm kiếm ...']");
    private final By clearSearchBtn = By.xpath("//input[@placeholder='Tìm kiếm ...']/following-sibling::button//*[name()='svg' and @data-testid='ClearIcon']");
    private final By advancedSearchIcon = By.cssSelector("[data-testid='FilterAltIcon']");
    private final By referrerPhoneInput = By.xpath("//input[@placeholder='Tìm kiếm theo người giới thiệu ...']");
    private final By searchButton = By.xpath("//div[contains(@class,'MuiDialog-paper') or contains(@class,'MuiDrawer-paper')]//button[normalize-space()='Tìm kiếm' or normalize-space()='Search']");
    private final By cancelButton = By.xpath("//div[contains(@class,'MuiDialog-paper') or contains(@class,'MuiDrawer-paper')]//button[normalize-space()='Hủy' or normalize-space()='Cancel' or normalize-space()='Close']");
    private final By clearFilterButton = By.xpath("//div[contains(@class,'MuiDialog-paper') or contains(@class,'MuiDrawer-paper')]//button[normalize-space()='Xóa bộ lọc' or normalize-space()='Clear' or normalize-space()='Clear filter']");
    
    // Table rows
    private final By tableRows = By.cssSelector("tbody tr");

    // Reload and export locators
    private final By btnReload = By.cssSelector("button[aria-label='add'] svg[viewBox='0 0 20 20']");
    private final By btnExportExcel = By.xpath("//button[contains(normalize-space(),'Xuất Excel')] | //*[name()='svg' and @data-testid='FileDownloadIcon']/parent::button | (//button[@aria-label='add'])[3]");

    private String autoGeneratedParentPhone = null;
    private String autoGeneratedStudentName = null;
    private String autoGeneratedParentEmail = null;
    private String autoGeneratedStudentPhone = null;
    private String currentStudentCode;

    // Getters for auto-generated data
    public String getAutoGeneratedStudentName() {
        return autoGeneratedStudentName;
    }

    public String getAutoGeneratedParentEmail() {
        return autoGeneratedParentEmail;
    }

    public String getAutoGeneratedStudentPhone() {
        return autoGeneratedStudentPhone;
    }

    private final By firstRowCode = By.cssSelector("tbody tr td:nth-child(2)");
    private final By firstRowPhone = By.cssSelector("tbody tr td:nth-child(6)");
    private final By btnXem = By.xpath("//li[contains(normalize-space(),'Xem') or contains(normalize-space(),'View')]");
    private final By btnSua = By.xpath("//li[contains(normalize-space(),'Sửa') or contains(normalize-space(),'Edit')]");
    private final By btnXoa = By.xpath("//li[contains(normalize-space(),'Xóa') or contains(normalize-space(),'Delete')]");
    private final By btnDong = By.xpath("//div[contains(@class,'MuiDialog-paper') or contains(@class,'MuiDrawer-paper')]//button[normalize-space()='Hủy' or normalize-space()='Cancel' or normalize-space()='Close' or not(contains(@class,'Error') or contains(@class,'error'))]");
    private final By btnXacNhanXoa = By.xpath("//div[contains(@class,'MuiDialog-paper') or contains(@class,'MuiDrawer-paper')]//button[normalize-space()='Xóa' or normalize-space()='Delete' or contains(@class,'Error') or contains(@class,'error')]");
    private final By detailParentNameField = By.xpath("//p[contains(text(),'PHHS')]/following::div//p[starts-with(text(),'H')]/following-sibling::p");
    private final By detailParentPhoneField = By.xpath("//p[contains(text(),'PHHS')]/following::div//p[starts-with(text(),'S')]/following-sibling::p");
    private final By detailParentGenderField = By.xpath("//p[contains(text(),'PHHS')]/following::div//p[starts-with(text(),'G')]/following-sibling::p");
    private final By detailStudentNameField = By.xpath("//p[contains(text(),'Học sinh')]/following::div//p[starts-with(text(),'H')]/following-sibling::p");
    private final By detailStudentCodeField = By.xpath("//p[contains(text(),'Học sinh')]/following::div//p[starts-with(text(),'M')]/following-sibling::p");
    private final By detailBirthdayField = By.xpath("//p[contains(text(),'Học sinh')]/following::div//p[starts-with(text(),'N')]/following-sibling::p");
    private final By detailStudentGenderField = By.xpath("//p[contains(text(),'Học sinh')]/following::div//p[starts-with(text(),'G')]/following-sibling::p");
    private final By menuItem = By.xpath("//li[contains(@class,'MuiMenuItem-root') or @role='menuitem']");

    public StudentPage(WebDriver driver) {
        super(driver);
    }

    // Dynamic Data Generators
    public String generateRandomParentPhone() {
        Random random = new Random();
        StringBuilder phone = new StringBuilder("09");
        for (int i = 0; i < 8; i++) {
            phone.append(random.nextInt(10));
        }
        autoGeneratedParentPhone = phone.toString();
        System.out.println("Đã sinh SĐT phụ huynh tự động: " + autoGeneratedParentPhone);
        return autoGeneratedParentPhone;
    }

    public String generateRandomStudentPhone() {
        Random random = new Random();
        StringBuilder phone = new StringBuilder("08");
        for (int i = 0; i < 8; i++) {
            phone.append(random.nextInt(10));
        }
        System.out.println("Đã sinh SĐT học viên tự động: " + phone);
        return phone.toString();
    }

    public String getAutoGeneratedParentPhone() {
        return autoGeneratedParentPhone;
    }

    public String getTargetStudentCode() {
        try {
            if (driver.findElements(firstRowCode).size() > 0) {
                String code = driver.findElement(firstRowCode).getText().trim();
                if (!code.isEmpty()) {
                    return code;
                }
            }
        } catch (Exception e) {
            System.out.println("Không thể đọc mã học viên từ bảng: " + e.getMessage());
        }
        System.out.println("Sử dụng mã học viên fallback: HV_AUTO_001");
        return "HV_AUTO_001";
    }

    public String readExistingPhoneFromTable() {
        try {
            if (driver.findElements(firstRowPhone).size() > 0) {
                String phone = driver.findElement(firstRowPhone).getText().trim();
                if (!phone.isEmpty()) {
                    return phone;
                }
            }
        } catch (Exception e) {
            System.out.println("Không thể đọc SĐT phụ huynh: " + e.getMessage());
        }
        return "0911223344";
    }

    // Creation Form Actions
    public void clickCreateNewButton() {
        try {
            clickJS(btnCreateNew);
            waitVisible(inputParentPhone);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Tạo mới: " + e.getMessage(), e);
        }
    }

    public void enterStudentInfo(
            String parentPhone, String pass, String parentName, String address, String email,
            String parentGender, String relationship, String otherRelationship,
            String studentName, String studentCode, String birthday, String studentGenderVal,
            String studentPhoneVal, String description, String currentSchool, String grade, String note, String status,
            String consultant, String referrerPhone
    ) {
        try {
            // SĐT Phụ huynh
            WebElement parentPhoneEl = driver.findElement(inputParentPhone);
            if (parentPhoneEl.isDisplayed() && parentPhoneEl.isEnabled() && parentPhoneEl.getAttribute("readonly") == null) {
                String phoneToEnter = (parentPhone != null && !parentPhone.isEmpty()) ? parentPhone : generateRandomParentPhone();
                type(inputParentPhone, phoneToEnter);
            }

            // Password
            if (pass != null && !pass.isEmpty()) {
                type(inputPass, pass);
            }

            // Parent Name
            if (parentName != null && !parentName.trim().isEmpty()) {
                type(inputParentName, parentName);
            }

            // Parent Address
            if (address != null && !address.trim().isEmpty()) {
                type(inputAddress, address);
            }

            // Parent Email
            if (email != null && !email.trim().isEmpty()) {
                if (email.contains("@") && !email.contains("_")) {
                    Random random = new Random();
                    String[] parts = email.split("@");
                    autoGeneratedParentEmail = parts[0] + "_" + (1000 + random.nextInt(9000)) + "@" + parts[1];
                } else {
                    autoGeneratedParentEmail = email;
                }
                type(inputEmail, autoGeneratedParentEmail);
            }

            // Parent Gender
            if (parentGender != null && !parentGender.isEmpty()) {
                click(inputParentGender);
                By option = By.xpath("//li[normalize-space()='" + parentGender + "' or contains(text(), '" + parentGender + "')]");
                waitVisible(option);
                clickJS(option);
                try {
                    wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(option));
                } catch (Exception ignored) {}
            }

            // Relationship
            if (relationship != null && !relationship.isEmpty()) {
                click(inputRelationship);
                By option = By.xpath("//li[normalize-space()='" + relationship + "' or contains(text(), '" + relationship + "')]");
                waitVisible(option);
                clickJS(option);
                try {
                    wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(option));
                } catch (Exception ignored) {}
            }

            // Other Relationship
            if (otherRelationship != null && !otherRelationship.trim().isEmpty()) {
                type(inputOtherRelationship, otherRelationship);
            }

            // Student Name
            if (studentName != null && !studentName.trim().isEmpty()) {
                if (!studentName.matches(".*\\d{3}")) {
                    autoGeneratedStudentName = studentName + " " + (100 + new Random().nextInt(900));
                } else {
                    autoGeneratedStudentName = studentName;
                }
                type(inputStudentName, autoGeneratedStudentName);
            }

            // Student Code
            if (studentCode != null && studentCode.equals("__NO_CHANGE__")) {
                System.out.println("Mã học viên ở trạng thái readonly/disabled hoặc không đổi, bỏ qua nhập");
            } else {
                WebElement codeEl = driver.findElement(inputStudentCode);
                boolean isCodeEditable = codeEl.isEnabled() && codeEl.getAttribute("readonly") == null;
                if (isCodeEditable && studentCode != null && !studentCode.trim().isEmpty()) {
                    type(inputStudentCode, studentCode);
                }
            }

            // Birthday
            if (birthday != null && !birthday.isEmpty()) {
                click(inputBirthday);
                type(inputBirthday, birthday);
            }

            // Student Gender
            if (studentGenderVal != null && !studentGenderVal.isEmpty()) {
                click(inputStudentGender);
                By option = By.xpath("//li[contains(text(), '" + studentGenderVal + "')]");
                waitVisible(option);
                clickJS(option);
                try {
                    wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(option));
                } catch (Exception ignored) {}
            }

            // Student Phone
            if (studentPhoneVal != null) {
                if (studentPhoneVal.isEmpty()) {
                    autoGeneratedStudentPhone = "";
                    WebElement phoneEl = driver.findElement(inputStudentPhone);
                    phoneEl.sendKeys(org.openqa.selenium.Keys.CONTROL + "a");
                    phoneEl.sendKeys(org.openqa.selenium.Keys.BACK_SPACE);
                } else {
                    autoGeneratedStudentPhone = studentPhoneVal;
                    type(inputStudentPhone, autoGeneratedStudentPhone);
                }
            } else {
                autoGeneratedStudentPhone = generateRandomStudentPhone();
                type(inputStudentPhone, autoGeneratedStudentPhone);
            }

            // Description
            if (description != null && !description.trim().isEmpty()) {
                type(inputDescription, description);
            }

            // Current School
            if (currentSchool != null && !currentSchool.trim().isEmpty()) {
                type(inputCurrentSchool, currentSchool);
            }

            // Grade
            if (grade != null && !grade.trim().isEmpty()) {
                click(inputGrade);
                By option = By.xpath("//li[contains(text(), '" + grade + "')]");
                waitVisible(option);
                clickJS(option);
                try {
                    wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(option));
                } catch (Exception ignored) {}
            }

            // Note
            if (note != null && !note.trim().isEmpty()) {
                type(inputNote, note);
            }

            // Status
            if (status != null && !status.trim().isEmpty()) {
                click(inputStatus);
                By option = By.xpath("//li[contains(text(), '" + status + "')]");
                waitVisible(option);
                clickJS(option);
                try {
                    wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(option));
                } catch (Exception ignored) {}
            }

            // Upload Image
            String imagePath = System.getProperty("user.dir") + File.separator + "image" + File.separator + "test.png";
            uploadImage(imagePath);

            // Consultant Info
            if (consultant != null && !consultant.trim().isEmpty()) {
                type(inputConsultant, consultant);
            }
            if (referrerPhone != null && !referrerPhone.trim().isEmpty()) {
                type(inputReferrerPhone, referrerPhone);
            }

        } catch (Exception e) {
            throw new RuntimeException("Không thể nhập thông tin học viên: " + e.getMessage(), e);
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

    public void submitForm() {
        try {
            click(btnSubmit);
        } catch (Exception e) {
            throw new RuntimeException("Không thể gửi form tạo mới: " + e.getMessage(), e);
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

    // Validation checks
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
                        System.out.println("PHÁT HIỆN LỖI TRÊN FORM HỌC VIÊN: " + msg);
                        hasError = true;
                    }
                }
            }
            if (hasError) {
                try {
                    org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
                    java.io.File source = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
                    java.io.File dest = new java.io.File(System.getProperty("user.dir") + File.separator + "target" + File.separator + "screenshots" + File.separator + "student_form_error_" + System.currentTimeMillis() + ".png");
                    if (!dest.getParentFile().exists()) {
                        dest.getParentFile().mkdirs();
                    }
                    org.apache.commons.io.FileUtils.copyFile(source, dest);
                    System.out.println("Đã lưu ảnh chụp lỗi form học viên tại: " + dest.getAbsolutePath());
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
                .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(tableRows));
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
                    if (isElementPresent(tableRows)) {
                        WebElement firstRow = driver.findElement(tableRows);
                        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofMillis(1000))
                            .until(org.openqa.selenium.support.ui.ExpectedConditions.stalenessOf(firstRow));
                    }
                } catch (Exception ignored) {
                }
                waitForTableToLoad();
                List<WebElement> rows = driver.findElements(tableRows);
                for (WebElement row : rows) {
                    List<WebElement> cells = row.findElements(By.tagName("td"));
                    if (cells.size() >= 6) {
                        Map<String, String> student = new HashMap<>();
                        student.put("code", cells.get(1).getText().trim());
                        student.put("name", cells.get(2).getText().trim());
                        student.put("grade", cells.get(3).getText().trim());
                        student.put("parentName", cells.get(4).getText().trim());
                        student.put("parentPhone", cells.get(5).getText().trim());
                        results.add(student);
                    }
                }
                return results;
            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("Cảnh báo: stale element khi lấy kết quả tìm kiếm học viên, thử lại lần " + (attempt + 1));
            } catch (Exception e) {
                throw new RuntimeException("Lỗi khi lấy kết quả tìm kiếm: " + e.getMessage(), e);
            }
        }
        throw new RuntimeException("Lỗi khi lấy kết quả tìm kiếm học viên: Thử lại 3 lần thất bại do stale element!");
    }

    public List<Map<String, String>> searchAndGetResults(String searchContent) {
        waitForTableToLoad();
        clearSearchInput();
        clickSearchBar();
        enterSearchContent(searchContent);
        return getSearchResults();
    }

    // Advanced Search Actions
    public void clickAdvancedSearchIcon() {
        try {
            click(advancedSearchIcon);
            waitVisible(referrerPhoneInput);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click icon tìm kiếm nâng cao: " + e.getMessage(), e);
        }
    }

    public void clickAdvancedSearchBar() {
        try {
            click(referrerPhoneInput);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click vào ô tìm kiếm nâng cao: " + e.getMessage(), e);
        }
    }

    public void enterAdvancedSearchContent(String content) {
        try {
            type(referrerPhoneInput, content);
        } catch (Exception e) {
            throw new RuntimeException("Không thể nhập nội dung tìm kiếm nâng cao: " + e.getMessage(), e);
        }
    }

    public void clickSearchButton() {
        try {
            click(searchButton);
            waitForTableToLoad();
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Tìm kiếm: " + e.getMessage(), e);
        }
    }

    public void clickCancelButton() {
        try {
            click(cancelButton);
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(referrerPhoneInput));
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Hủy: " + e.getMessage(), e);
        }
    }

    public void clickClearFilterButton() {
        try {
            click(clearFilterButton);
            waitForTableToLoad();
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Xóa bộ lọc: " + e.getMessage(), e);
        }
    }

    // Detail/Edit/Delete Page Actions
    public void findStudentByCode(String studentCode) {
        this.currentStudentCode = studentCode;
        By row = By.xpath("//td/div[text()='" + studentCode + "']");
        waitVisible(row);
        System.out.println("Đã tìm thấy học viên: " + studentCode);
    }

    public void clickMenu3Dot() {
        if (currentStudentCode == null || currentStudentCode.isEmpty()) {
            currentStudentCode = getTargetStudentCode();
        }
        By menuBtn = By.xpath(
                "//td/a[contains(text(),'" + currentStudentCode + "')]/parent::td/following-sibling::td//*[name()='svg' and @data-testid='MoreHorizIcon']/parent::*"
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

    public Map<String, String> getStudentDetails() {
        Map<String, String> details = new HashMap<>();
        try {
            waitVisible(detailParentNameField);
            wait.until(d -> !d.findElement(detailStudentCodeField).getText().trim().isEmpty());

            // Phụ huynh
            details.put("parentName", driver.findElement(detailParentNameField).getText().trim());
            details.put("parentPhone", driver.findElement(detailParentPhoneField).getText().trim());
            details.put("parentGender", driver.findElement(detailParentGenderField).getText().trim());

            // Học sinh
            details.put("name", driver.findElement(detailStudentNameField).getText().trim());
            details.put("code", driver.findElement(detailStudentCodeField).getText().trim());
            details.put("birthday", driver.findElement(detailBirthdayField).getText().trim());
            details.put("gender", driver.findElement(detailStudentGenderField).getText().trim());

            return details;
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi lấy chi tiết học viên: " + e.getMessage(), e);
        }
    }

    public void clickXoa() {
        try {
            click(btnXoa);
            waitVisible(By.xpath("//div[@role='dialog']"));
        } catch (Exception e) {
            throw new RuntimeException("Không thể click Xóa: " + e.getMessage(), e);
        }
    }

    public void clickDong() {
        try {
            click(btnDong);
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@role='dialog']")));
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Đóng: " + e.getMessage(), e);
        }
    }

    public void xacNhanXoa() {
        try {
            click(btnXacNhanXoa);
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@role='dialog']")));
        } catch (Exception e) {
            throw new RuntimeException("Không thể xác nhận xóa: " + e.getMessage(), e);
        }
    }

    // Reload and export list
    public void clickReloadButton() {
        try {
            click(btnReload);
            waitForTableToLoad();
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Tải lại trang: " + e.getMessage(), e);
        }
    }

    public void clickExportButton() {
        try {
            click(btnExportExcel);
        } catch (Exception e) {
            throw new RuntimeException("Không thể click nút Xuất Excel: " + e.getMessage(), e);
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

    public boolean checkExistsInCurrentPage(String studentCode) {
        List<WebElement> rows = driver.findElements(tableRows);
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 2) {
                String code = cells.get(1).getText().trim();
                if (code.equals(studentCode)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean studentExistsWithReload(String studentCode, boolean shouldExist) {
        boolean exists = !shouldExist;
        for (int attempt = 0; attempt < 3; attempt++) {
            reloadPage();
            waitForTableToLoad();
            exists = checkExistsInCurrentPage(studentCode);
            if (exists == shouldExist) {
                break;
            }
            System.out.println("Kiểm tra sự tồn tại của học viên " + studentCode + " chưa khớp mong muốn (" + shouldExist + "), thử lại... Lần thử: " + (attempt + 1));
        }
        return exists;
    }

    public boolean isStudentListDisplayed() {
        try {
            waitVisible(tableRows);
            return driver.findElements(tableRows).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public void waitForRedirectToList() {
        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlMatches(".*/students(\\?.*)?$"));
            waitVisible(searchInput);
        } catch (Exception e) {
            clickBackButton();
        }
    }

    public void goBack() {
        navigateBack();
        waitVisible(searchInput);
    }

    public Map<String, String> getRowDataFromTable(String code) {
        org.openqa.selenium.support.ui.WebDriverWait pageWait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15));
        pageWait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlMatches(".*/students(\\?.*)?$"));
        
        waitVisible(searchInput);
        waitClickable(searchInput);

        for (int attempt = 0; attempt < 3; attempt++) {
            searchAndGetResults(code);
            List<WebElement> rows = driver.findElements(tableRows);
            
            if (rows.isEmpty()) {
                clearSearchInput();
                waitForTableToLoad();
                rows = driver.findElements(tableRows);
            }
            
            for (WebElement row : rows) {
                List<WebElement> cells = row.findElements(By.tagName("td"));
                if (cells.size() >= 5) {
                    String actualCode = cells.get(1).getText().trim();
                    if (actualCode.equals(code)) {
                        Map<String, String> data = new HashMap<>();
                        data.put("code", actualCode);
                        data.put("name", cells.get(2).getText().trim());
                        data.put("parentName", cells.get(4).getText().trim());
                        return data;
                    }
                }
            }
            reloadPage();
        }
        return null;
    }
}
