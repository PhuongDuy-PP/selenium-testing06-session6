# Selenium Automation Testing Project

## Mô tả dự án
Đây là một dự án automation testing sử dụng Selenium WebDriver 4.27 với Java 17, được thiết kế theo mô hình Page Object Model và sử dụng ExtentReports để tạo báo cáo test.

## Công nghệ sử dụng
- **Java**: 17
- **Selenium WebDriver**: 4.27.0
- **TestNG**: 7.8.0
- **ExtentReports**: 5.1.1
- **WebDriverManager**: 5.6.2
- **Maven**: Quản lý dependencies

## Cấu trúc dự án
```
src/
├── main/java/
│   └── pages/
│       ├── LoginPage.java      # Page Object cho trang đăng nhập
│       └── HomePage.java       # Page Object cho trang chủ
└── test/java/
    └── tests/
        ├── BaseTest.java       # Base class chứa setup WebDriver và ExtentReports
        └── LoginTest.java      # Test cases cho chức năng đăng nhập

test-output/
└── ExtentReport.html          # Báo cáo test tự động sinh ra

testng.xml                     # Cấu hình TestNG
pom.xml                       # Maven dependencies
```

## Website test
- **URL**: https://demo6.cybersoft.edu.vn
- **Login URL**: https://demo6.cybersoft.edu.vn/login
- **Username**: string
- **Password**: 123456
- **Mô tả**: Website có cả trang chủ medical và trang login riêng biệt

## Các test cases
### Login Tests (ActualLoginTest):
1. **testExploreLoginPage**: Khám phá cấu trúc trang login thực tế
2. **testValidLoginWithRealCredentials**: Test đăng nhập với thông tin string/123456
3. **testLoginPageJavaScriptFeatures**: Demo JavaScript Executor trên trang login

### Medical Website Tests (MedicalWebsiteTest):
4. **testSearchFunctionality**: Kiểm tra chức năng tìm kiếm
5. **testEmailSubscription**: Kiểm tra đăng ký email newsletter
6. **testDepartmentNavigation**: Kiểm tra navigation giữa các phòng khám
7. **testFaqInteraction**: Kiểm tra tương tác với FAQ accordion
8. **testJavaScriptFeatures**: Demo JavaScript Executor trên trang chủ

## Tính năng JavaScript Executor
Dự án sử dụng JavaScript Executor để:
- Highlight các elements với border colors
- Smooth scrolling và scroll control
- Thay đổi background color và style của elements
- Tạo dynamic elements (banner, debug panel)
- Thay đổi document title
- Tạo hiệu ứng animation và transform
- Tương tác với DOM elements một cách linh hoạt

## Cách chạy test

### 1. Cài đặt requirements
```bash
# Đảm bảo đã cài Java 17
java -version

# Clone hoặc download project
# Mở terminal trong thư mục project
```

### 2. Chạy test bằng Maven
```bash
# Compile project
mvn clean compile

# Chạy tests
mvn test

# Hoặc chạy với TestNG XML
mvn clean test -DsuiteXmlFile=testng.xml
```

### 3. Chạy test bằng IDE
- Import project vào IntelliJ IDEA hoặc Eclipse
- Right-click vào `testng.xml` > Run
- Hoặc right-click vào class `LoginTest` > Run

## Xem báo cáo test
Sau khi chạy test, mở file `test-output/ExtentReport.html` trong browser để xem báo cáo chi tiết với:
- Số lượng test pass/fail
- Screenshots (nếu có)
- Log chi tiết của từng test step
- Thông tin system environment

## Lưu ý
- Project sử dụng WebDriverManager để tự động download và quản lý Chrome driver
- Browser sẽ tự động mở ở chế độ maximize
- Implicit wait được set là 10 giây
- Các utility methods đơn giản để dễ sử dụng cho người mới học automation

## Tác giả
Automation Testing Project - Session 6
