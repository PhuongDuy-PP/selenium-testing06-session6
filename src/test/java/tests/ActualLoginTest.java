package tests;

import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ActualLoginTest extends BaseTest {
    
    @Test
    public void testSimpleLoginPageExplore() {
        test = extent.createTest("Simple Login Page Explore", "Khám phá trang login đơn giản");
        
        try {
            // Mở trang login
            driver.get("https://demo6.cybersoft.edu.vn/login");
            test.log(Status.INFO, "Đã mở trang login");
            
            waitFor(2);
            
            // Lấy thông tin trang
            String title = driver.getTitle();
            String url = driver.getCurrentUrl();
            
            test.log(Status.INFO, "Title: " + title);
            test.log(Status.INFO, "URL: " + url);
            
            // Highlight input fields bằng JavaScript
            js.executeScript("var inputs = document.querySelectorAll('input'); " +
                           "for(var i = 0; i < inputs.length; i++) { " +
                           "  inputs[i].style.border = '3px solid red'; " +
                           "}");
            
            test.log(Status.INFO, "Đã highlight các input fields");
            
            // Highlight buttons
            js.executeScript("var buttons = document.querySelectorAll('button'); " +
                           "for(var i = 0; i < buttons.length; i++) { " +
                           "  buttons[i].style.border = '3px solid blue'; " +
                           "}");
            
            test.log(Status.INFO, "Đã highlight các buttons");
            
            waitFor(3);
            
            test.log(Status.PASS, "Khám phá trang login thành công");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Lỗi: " + e.getMessage());
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
    
    @Test
    public void testSimpleLogin() {
        test = extent.createTest("Simple Login Test", "Test đăng nhập đơn giản");
        
        try {
            // Mở trang login
            driver.get("https://demo6.cybersoft.edu.vn/login");
            test.log(Status.INFO, "Đã mở trang login");
            
            waitFor(2);
            
            // Tìm và điền username
            boolean foundUsername = fillUsernameField();
            test.log(Status.INFO, "Tìm username field: " + (foundUsername ? "Thành công" : "Không tìm thấy"));
            
            // Tìm và điền password
            boolean foundPassword = fillPasswordField();
            test.log(Status.INFO, "Tìm password field: " + (foundPassword ? "Thành công" : "Không tìm thấy"));
            
            // Tìm và click login button
            boolean foundLoginBtn = clickLoginButton();
            test.log(Status.INFO, "Tìm login button: " + (foundLoginBtn ? "Thành công" : "Không tìm thấy"));
            
            waitFor(3);
            
            // Kiểm tra kết quả
            String newUrl = driver.getCurrentUrl();
            test.log(Status.INFO, "URL sau login: " + newUrl);
            
            if (!newUrl.equals("https://demo6.cybersoft.edu.vn/login")) {
                test.log(Status.PASS, "Có thể đăng nhập thành công - URL đã thay đổi");
            } else {
                test.log(Status.INFO, "Vẫn ở trang login");
            }
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Lỗi: " + e.getMessage());
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
    
    @Test
    public void testJavaScriptDemo() {
        test = extent.createTest("JavaScript Demo", "Demo các tính năng JavaScript đơn giản");
        
        try {
            // Mở trang login
            driver.get("https://demo6.cybersoft.edu.vn/login");
            test.log(Status.INFO, "Đã mở trang login");
            
            waitFor(2);
            
            // 1. Thay đổi title
            js.executeScript("document.title = '🤖 Automation Test';");
            test.log(Status.INFO, "Đã thay đổi title thành: " + driver.getTitle());
            
            // 2. Thêm banner
            js.executeScript("var banner = document.createElement('div'); " +
                           "banner.innerHTML = '<h2 style=\"background: green; color: white; text-align: center; padding: 10px;\">🤖 AUTOMATION TESTING</h2>'; " +
                           "document.body.insertBefore(banner, document.body.firstChild);");
            test.log(Status.INFO, "Đã thêm banner automation");
            
            waitFor(2);
            
            // 3. Highlight tất cả elements
            js.executeScript("var allElements = document.querySelectorAll('input, button'); " +
                           "for(var i = 0; i < allElements.length; i++) { " +
                           "  allElements[i].style.backgroundColor = 'yellow'; " +
                           "  allElements[i].style.border = '2px solid red'; " +
                           "}");
            test.log(Status.INFO, "Đã highlight tất cả input và button");
            
            waitFor(2);
            
            // 4. Scroll demonstration
            scrollToBottom();
            waitFor(1);
            js.executeScript("window.scrollTo(0, 0);");
            test.log(Status.INFO, "Đã demo scroll");
            
            test.log(Status.PASS, "Demo JavaScript thành công");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Lỗi: " + e.getMessage());
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
    
    // Helper methods - đơn giản hóa
    private boolean fillUsernameField() {
        String[] selectors = {
            "input[name='username']",
            "input[id='username']", 
            "input[type='text']"
        };
        
        for (String selector : selectors) {
            try {
                Boolean exists = (Boolean) js.executeScript("return document.querySelector('" + selector + "') !== null;");
                if (exists) {
                    js.executeScript("var elem = document.querySelector('" + selector + "'); " +
                                   "elem.style.backgroundColor = 'lightgreen'; " +
                                   "elem.value = 'string';");
                    return true;
                }
            } catch (Exception e) {
                // Tiếp tục thử selector tiếp theo
            }
        }
        return false;
    }
    
    private boolean fillPasswordField() {
        String[] selectors = {
            "input[name='password']",
            "input[id='password']",
            "input[type='password']"
        };
        
        for (String selector : selectors) {
            try {
                Boolean exists = (Boolean) js.executeScript("return document.querySelector('" + selector + "') !== null;");
                if (exists) {
                    js.executeScript("var elem = document.querySelector('" + selector + "'); " +
                                   "elem.style.backgroundColor = 'lightblue'; " +
                                   "elem.value = '123456';");
                    return true;
                }
            } catch (Exception e) {
                // Tiếp tục thử selector tiếp theo
            }
        }
        return false;
    }
    
    private boolean clickLoginButton() {
        String[] selectors = {
            "button[type='submit']",
            "input[type='submit']",
            "button:contains('Login')",
            ".btn-primary"
        };
        
        for (String selector : selectors) {
            try {
                Boolean exists = (Boolean) js.executeScript("return document.querySelector('" + selector + "') !== null;");
                if (exists) {
                    js.executeScript("var btn = document.querySelector('" + selector + "'); " +
                                   "btn.style.backgroundColor = 'orange'; " +
                                   "setTimeout(function() { btn.click(); }, 1000);");
                    return true;
                }
            } catch (Exception e) {
                // Tiếp tục thử selector tiếp theo
            }
        }
        return false;
    }
}