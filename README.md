# YoEdu Test Automation Framework

Dự án kiểm thử tự động (Test Automation) cho hệ thống quản lý đào tạo **YoEdu** (phân hệ Quản lý Phòng học & Học viên), được xây dựng trên nền tảng **Java**, áp dụng mô hình phát triển hướng hành vi **BDD (Behavior-Driven Development)** với **Cucumber**, kết hợp **Selenium WebDriver** và **TestNG** để hỗ trợ chạy kiểm thử song song (Parallel Execution) tối ưu hiệu năng.

---

## 🚀 Tính Năng Nổi Bật (Key Features)

- **BDD Gherkin Scenarios**: Kịch bản kiểm thử dễ đọc, dễ hiểu cho cả các thành viên phi kỹ thuật (Product Owner, QA, Client).
- **Mô hình Page Object Model (POM)**: Phân tách rõ ràng giữa cấu trúc trang (UI Locators/Actions) và logic kịch bản kiểm thử, giúp dễ bảo trì và mở rộng.
- **Parallel Execution (Chạy song song)**: Tích hợp TestNG với cơ chế `ThreadLocal<WebDriver>` đảm bảo an toàn luồng (Thread-safety) khi chạy nhiều test cases đồng thời.
- **Dependency Injection (PicoContainer)**: Chia sẻ trạng thái và WebDriver instance (`ContextSteps`) giữa các Step Definition một cách chuẩn xác và sạch sẽ.
- **Báo cáo trực quan (Rich Reporting)**: Tích hợp `maven-cucumber-reporting` (Masterthought) để xuất báo cáo HTML chuyên nghiệp, chi tiết biểu đồ kết quả chạy.

---

## 🛠️ Công Nghệ Sử Dụng (Tech Stack)

- **Ngôn ngữ lập trình**: Java 17
- **Framework kiểm thử**: Cucumber JVM 7.x & TestNG
- **Thư viện tương tác trình duyệt**: Selenium WebDriver 4.x
- **Quản lý WebDriver**: WebDriverManager 5.x (Tự động tải và cấu hình ChromeDriver phù hợp với phiên bản trình duyệt)
- **Quản lý dự án & Build**: Maven
- **Đọc dữ liệu bổ trợ**: Fillo (Xử lý file Excel), RestAssured (Hỗ trợ API testing tích hợp)

---

## 📁 Cấu Trúc Thư Mục Dự Án (Project Structure)

```text
d:\Yoedu_Phonghoc_Hocvien_Test-main
├── .vscode/                     # Cấu hình IDE VSCode
├── downloads/                   # Thư mục lưu file tải về trong quá trình test (như Excel)
├── src
│   ├── main
│   │   └── resources
│   │       ├── apiURL.json              # Chứa các endpoint API phục vụ kiểm thử
│   │       ├── application.properties   # Cấu hình môi trường (URL, Browser, Timeouts...)
│   │       ├── errorMessage.properties  # Lưu trữ các thông báo lỗi hệ thống cần đối chiếu
│   │       └── data.properties          # File dữ liệu phụ (không sử dụng trực tiếp)
│   └── test
│       ├── java
│       │   ├── common
│       │   │   ├── CommonFunctions.java   # Hàm tiện ích chung (đọc cấu hình, tạo số ngẫu nhiên, đợi element...)
│       │   │   ├── CommonSteps.java       # Các bước step definition dùng chung (mở trang, verify title...)
│       │   │   ├── ContextSteps.java      # Quản lý vòng đời WebDriver (@Before, @After setup/teardown)
│       │   │   ├── RunParallel.java       # Test Runner của TestNG chạy song song kịch bản Cucumber
│       │   │   └── ThreadWebDriver.java   # Wrapper ThreadLocal quản lý WebDriver an toàn đa luồng
│       │   ├── pageObject                 # Các lớp đối tượng trang (Page Objects)
│       │   │   ├── BasePage.java          # Lớp cha định nghĩa các tương tác UI cơ bản (click, type, wait...)
│       │   │   ├── LoginPage.java         # Quản lý màn hình Đăng nhập
│       │   │   ├── DashboardPage.java     # Quản lý thanh điều hướng và bảng điều khiển chung
│       │   │   ├── ClassroomPage.java     # Quản lý UI & tương tác phòng học
│       │   │   └── StudentPage.java       # Quản lý UI & tương tác học viên
│       │   └── stepsDefinition            # Ánh xạ mã nguồn kịch bản Gherkin sang Java
│       │       ├── ClassroomCreateSteps.java
│       │       ├── ClassroomDeleteSteps.java
│       │       ├── ClassroomSearchSteps.java
│       │       ├── ClassroomStatusSteps.java
│       │       ├── ClassroomViewEditSteps.java
│       │       ├── CommonSteps.java
│       │       ├── StudentCreateSteps.java
│       │       ├── StudentDeleteSteps.java
│       │       ├── StudentMiscSteps.java
│       │       ├── StudentSearchSteps.java
│       │       └── StudentViewEditSteps.java
│       └── resources
│           ├── feature                    # Nơi lưu trữ kịch bản kiểm thử dạng file .feature
│           │   ├── ManagementClassRoom.feature  # Kịch bản kiểm thử Quản lý Phòng Học
│           │   └── ManagementStudents.feature   # Kịch bản kiểm thử Quản lý Học Viên
│           └── testdata                   # Thư mục chứa dữ liệu test dạng properties
│               ├── classroom.properties         # Dữ liệu test cho Phòng học
│               ├── login.properties             # Dữ liệu đăng nhập hệ thống
│               └── student.properties           # Dữ liệu test cho Học viên
├── pom.xml                      # Quản lý thư viện và plugin Maven
└── testng.xml                   # Tệp cấu hình chạy test suite của TestNG
```

---

## 🎯 Các Kịch Bản Kiểm Thử Được Phủ Sóng (Test Scenarios)

### 1. Quản lý Phòng học (`ManagementClassRoom.feature`)
* **Tạo mới**: Tạo thành công phòng học với đầy đủ/chỉ trường bắt buộc; Kiểm tra validate khi thiếu trường bắt buộc hoặc trùng Mã phòng học.
* **Xem chi tiết**: Tìm kiếm phòng học hiện có và xem thông tin chi tiết.
* **Chỉnh sửa**: Cập nhật thông tin phòng học đã tồn tại.
* **Xóa**: Thực hiện xóa thành công hoặc hủy lệnh xóa phòng học.
* **Tìm kiếm**: Tìm kiếm phòng học theo Mã hoặc Tên thông qua Search bar.

### 2. Quản lý Học viên (`ManagementStudents.feature`)
* **Tạo mới**: Tạo học viên thành công (kèm tải lên hình ảnh đại diện); Kiểm tra validate trùng số điện thoại hoặc thiếu thông tin bắt buộc.
* **Xem & Sửa**: Xem chi tiết thông tin và cập nhật dữ liệu học viên.
* **Xóa**: Xóa học viên khỏi hệ thống.
* **Tìm kiếm**: Tìm kiếm cơ bản (Tên, SĐT, Mã) và Tìm kiếm nâng cao kết hợp nhiều bộ lọc.
* **Tải lại danh sách (Reload)** và **Xuất báo cáo Excel** của học viên.

---

## ⚙️ Cài Đặt & Cấu Hình (Setup)

### Yêu Cầu Hệ Thống (Prerequisites)
1. **Java Development Kit (JDK)**: Phiên bản 17.
2. **Apache Maven**: Phiên bản 3.6 trở lên.
3. **Google Chrome**: Đã cài đặt trên máy chạy kiểm thử.

### Cấu Hình Môi Trường & Dữ Liệu
* Cấu hình chính nằm trong file [application.properties](file:///d:/Yoedu_Phonghoc_Hocvien_Test-main/src/main/resources/application.properties):
  ```properties
  browserName=chrome
  osName=Windows
  baseUrl=https://management.yoedu.vn
  timeSleep=3000
  objectTimeout=10
  ```
* Dữ liệu test được lưu và tải từ thư mục `src/test/resources/testdata/` bao gồm các file:
  * [login.properties](file:///d:/Yoedu_Phonghoc_Hocvien_Test-main/src/test/resources/testdata/login.properties) (Thông tin tài khoản đăng nhập)
  * [classroom.properties](file:///d:/Yoedu_Phonghoc_Hocvien_Test-main/src/test/resources/testdata/classroom.properties) (Thông tin tạo mới/tìm kiếm phòng học)
  * [student.properties](file:///d:/Yoedu_Phonghoc_Hocvien_Test-main/src/test/resources/testdata/student.properties) (Thông tin học viên mẫu)

---

## 🏃 Hướng Dẫn Chạy Test (Execution)

### 1. Chạy thông qua Dòng lệnh (CLI)
Mở thư mục gốc của dự án trên Terminal/Command Prompt và thực thi lệnh:
```bash
mvn clean test
```

### 2. Chạy từ IDE (IntelliJ IDEA / Eclipse / VS Code)
- Mở class [RunParallel.java](file:///d:/Yoedu_Phonghoc_Hocvien_Test-main/src/test/java/common/RunParallel.java) hoặc file [testng.xml](file:///d:/Yoedu_Phonghoc_Hocvien_Test-main/testng.xml).
- Click chuột phải chọn **Run 'RunParallel'** hoặc **Run 'testng.xml'**.

*Lưu ý:* Có thể lọc chạy theo Tag bằng cách cập nhật tham số `tags` trong `@CucumberOptions` ở class `RunParallel.java` (ví dụ: `tags = "@SmokeTest"` hoặc `tags = "@Regression"`).

---

## 📊 Báo Cáo Kiểm Thử (Reporting)

Sau khi quá trình chạy test hoàn tất, hệ thống sẽ tự động tổng hợp kết quả và sinh các định dạng báo cáo tại thư mục `target/`:

1. **Cucumber HTML Report**: 
   - Đường dẫn: `target/cucumber/index.html`
   - Báo cáo trực quan tích hợp sẵn của Cucumber.
2. **Masterthought Advanced Report**:
   - Đường dẫn: `target/cucumber-html-reports/overview-features.html` (được tạo bởi plugin `maven-cucumber-reporting`).
   - Cung cấp biểu đồ tròn (Pie chart), thống kê thời gian chạy chi tiết của từng Step, Scenario, và Feature.
