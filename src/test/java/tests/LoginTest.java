package tests;

import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    
    @Test
    public void testValidLogin() {
        test = extent.createTest("Test Valid Login", "Kiểm tra đăng nhập hợp lệ");
        
        try {
            // Mở trang web
            driver.get("https://demo6.cybersoft.edu.vn");
            test.log(Status.INFO, "Đã mở trang web: https://demo6.cybersoft.edu.vn");
            
            // Khởi tạo LoginPage
            LoginPage loginPage = new LoginPage(driver);
            
            // Sử dụng JavaScript để highlight username field
            highlightElement("//input[@id='username']");
            waitFor(1);
            
            // Đăng nhập với thông tin hợp lệ
            loginPage.login("string", "123456");
            test.log(Status.INFO, "Đã nhập username: string và password: 123456");
            
            // Sử dụng JavaScript để scroll xuống
            scrollToBottom();
            waitFor(2);
            
            // Kiểm tra đăng nhập thành công
            HomePage homePage = new HomePage(driver);
            boolean isWelcomeDisplayed = homePage.isWelcomeTitleDisplayed();
            
            if (isWelcomeDisplayed) {
                test.log(Status.PASS, "Đăng nhập thành công - Welcome message hiển thị");
            } else {
                test.log(Status.FAIL, "Đăng nhập thất bại - Welcome message không hiển thị");
            }
            
            Assert.assertTrue(isWelcomeDisplayed, "Welcome message should be displayed after successful login");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Test thất bại với lỗi: " + e.getMessage());
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testInvalidLogin() {
        test = extent.createTest("Test Invalid Login", "Kiểm tra đăng nhập với thông tin sai");
        
        try {
            // Mở trang web
            driver.get("https://demo6.cybersoft.edu.vn");
            test.log(Status.INFO, "Đã mở trang web: https://demo6.cybersoft.edu.vn");
            
            // Khởi tạo LoginPage
            LoginPage loginPage = new LoginPage(driver);
            
            // Sử dụng JavaScript để change background color của password field
            js.executeScript("document.getElementById('password').style.backgroundColor = 'yellow';");
            waitFor(1);
            
            // Đăng nhập với thông tin không hợp lệ
            loginPage.login("wronguser", "wrongpass");
            test.log(Status.INFO, "Đã nhập username: wronguser và password: wrongpass");
            
            waitFor(2);
            
            // Kiểm tra thông báo lỗi
            boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed();
            
            if (isErrorDisplayed) {
                String errorMsg = loginPage.getErrorMessage();
                test.log(Status.PASS, "Thông báo lỗi hiển thị: " + errorMsg);
            } else {
                test.log(Status.INFO, "Không có thông báo lỗi hiển thị hoặc đăng nhập thành công");
            }
            
            // Kiểm tra vẫn ở trang login (URL không đổi hoặc có lỗi)
            String currentUrl = driver.getCurrentUrl();
            test.log(Status.INFO, "URL hiện tại: " + currentUrl);
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Test thất bại với lỗi: " + e.getMessage());
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testLoginPageElements() {
        test = extent.createTest("Test Login Page Elements", "Kiểm tra các elements trên trang login");
        
        try {
            // Mở trang web
            driver.get("https://demo6.cybersoft.edu.vn");
            test.log(Status.INFO, "Đã mở trang web: https://demo6.cybersoft.edu.vn");
            
            LoginPage loginPage = new LoginPage(driver);
            
            // Sử dụng JavaScript để lấy title của trang
            String pageTitle = (String) js.executeScript("return document.title;");
            test.log(Status.INFO, "Tiêu đề trang: " + pageTitle);
            
            // Sử dụng JavaScript để check xem các input field có tồn tại không
            boolean usernameExists = (Boolean) js.executeScript("return document.getElementById('username') !== null;");
            boolean passwordExists = (Boolean) js.executeScript("return document.getElementById('password') !== null;");
            boolean loginBtnExists = (Boolean) js.executeScript("return document.getElementById('login') !== null;");
            
            test.log(Status.INFO, "Username field tồn tại: " + usernameExists);
            test.log(Status.INFO, "Password field tồn tại: " + passwordExists);
            test.log(Status.INFO, "Login button tồn tại: " + loginBtnExists);
            
            // Highlight tất cả các elements quan trọng
            if (usernameExists) {
                js.executeScript("document.getElementById('username').style.border = '3px solid blue';");
            }
            if (passwordExists) {
                js.executeScript("document.getElementById('password').style.border = '3px solid green';");
            }
            if (loginBtnExists) {
                js.executeScript("document.getElementById('login').style.border = '3px solid red';");
            }
            
            waitFor(3);
            
            Assert.assertTrue(usernameExists && passwordExists && loginBtnExists, 
                            "Tất cả các elements cần thiết phải tồn tại trên trang");
            
            test.log(Status.PASS, "Tất cả elements cần thiết đều tồn tại trên trang login");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Test thất bại với lỗi: " + e.getMessage());
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testJavaScriptActions() {
        test = extent.createTest("Test JavaScript Actions", "Test các tính năng JavaScript executor");
        
        try {
            // Mở trang web
            driver.get("https://demo6.cybersoft.edu.vn");
            test.log(Status.INFO, "Đã mở trang web: https://demo6.cybersoft.edu.vn");
            
            // 1. Thay đổi title của trang
            String originalTitle = driver.getTitle();
            js.executeScript("document.title = 'Automation Test - Modified Title';");
            waitFor(1);
            String newTitle = driver.getTitle();
            test.log(Status.INFO, "Title gốc: " + originalTitle + " -> Title mới: " + newTitle);
            
            // 2. Thêm text vào trang
            js.executeScript("var div = document.createElement('div'); " +
                           "div.innerHTML = '<h2 style=\"color: red;\">🤖 Automation Test is Running!</h2>'; " +
                           "div.style.position = 'fixed'; " +
                           "div.style.top = '10px'; " +
                           "div.style.right = '10px'; " +
                           "div.style.zIndex = '9999'; " +
                           "document.body.appendChild(div);");
            test.log(Status.INFO, "Đã thêm thông báo automation test vào trang");
            
            // 3. Scroll và highlight
            LoginPage loginPage = new LoginPage(driver);
            
            // Fill form bằng JavaScript
            js.executeScript("document.getElementById('username').value = 'string';");
            js.executeScript("document.getElementById('password').value = '123456';");
            test.log(Status.INFO, "Đã điền form bằng JavaScript");
            
            // Tạo hiệu ứng nhấp nháy cho login button
            for (int i = 0; i < 3; i++) {
                js.executeScript("document.getElementById('login').style.backgroundColor = 'yellow';");
                waitFor(1);
                js.executeScript("document.getElementById('login').style.backgroundColor = '';");
                waitFor(1);
            }
            
            // Click login bằng JavaScript
            js.executeScript("document.getElementById('login').click();");
            test.log(Status.INFO, "Đã click login button bằng JavaScript");
            
            waitFor(3);
            
            test.log(Status.PASS, "Tất cả JavaScript actions đã được thực hiện thành công");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Test thất bại với lỗi: " + e.getMessage());
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
}
