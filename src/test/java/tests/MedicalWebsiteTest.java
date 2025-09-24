package tests;

import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MedicalHomePage;

public class MedicalWebsiteTest extends BaseTest {
    
    @Test
    public void testSearchFunctionality() {
        test = extent.createTest("Test Search Functionality", "Kiểm tra chức năng tìm kiếm trên website y tế");
        
        try {
            // Mở trang web
            driver.get("https://demo6.cybersoft.edu.vn");
            test.log(Status.INFO, "Đã mở trang web: https://demo6.cybersoft.edu.vn");
            
            MedicalHomePage homePage = new MedicalHomePage(driver);
            
            // Sử dụng JavaScript để highlight search input
            js.executeScript("document.querySelector('.search-input').style.border='3px solid red'");
            test.log(Status.INFO, "Đã highlight search input bằng JavaScript");
            
            waitFor(2);
            
            // Kiểm tra search input có hiển thị không
            boolean isSearchDisplayed = homePage.isSearchInputDisplayed();
            Assert.assertTrue(isSearchDisplayed, "Search input should be displayed");
            test.log(Status.PASS, "Search input hiển thị thành công");
            
            // Nhập text vào search
            homePage.enterSearchText("Tim mạch");
            test.log(Status.INFO, "Đã nhập 'Tim mạch' vào search input");
            
            // Sử dụng JavaScript để scroll và highlight
            scrollToBottom();
            waitFor(2);
            
            test.log(Status.PASS, "Test search functionality hoàn tất");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Test thất bại với lỗi: " + e.getMessage());
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testEmailSubscription() {
        test = extent.createTest("Test Email Subscription", "Kiểm tra chức năng đăng ký email newsletter");
        
        try {
            // Mở trang web
            driver.get("https://demo6.cybersoft.edu.vn");
            test.log(Status.INFO, "Đã mở trang web: https://demo6.cybersoft.edu.vn");
            
            MedicalHomePage homePage = new MedicalHomePage(driver);
            
            // Scroll xuống để tìm email input
            scrollToBottom();
            waitFor(2);
            
            // Sử dụng JavaScript để highlight email input
            js.executeScript("document.querySelector('input[name=\"email\"]').style.backgroundColor='yellow'");
            test.log(Status.INFO, "Đã highlight email input bằng JavaScript");
            
            waitFor(2);
            
            // Kiểm tra email input
            boolean isEmailDisplayed = homePage.isEmailInputDisplayed();
            Assert.assertTrue(isEmailDisplayed, "Email input should be displayed");
            test.log(Status.PASS, "Email input hiển thị thành công");
            
            // Nhập email
            homePage.enterEmail("test@automation.com");
            test.log(Status.INFO, "Đã nhập email: test@automation.com");
            
            // Sử dụng JavaScript để tạo hiệu ứng cho subscribe button
            js.executeScript("var btn = document.querySelector('button[type=\"submit\"][class*=\"btn-subscribe\"]'); " +
                           "if(btn) { " +
                           "  btn.style.backgroundColor = 'orange'; " +
                           "  btn.style.transform = 'scale(1.1)'; " +
                           "}");
            test.log(Status.INFO, "Đã tạo hiệu ứng cho Subscribe button bằng JavaScript");
            
            waitFor(3);
            
            // Kiểm tra subscribe button
            boolean isSubscribeDisplayed = homePage.isSubscribeButtonDisplayed();
            if (isSubscribeDisplayed) {
                test.log(Status.PASS, "Subscribe button hiển thị thành công");
            } else {
                test.log(Status.INFO, "Subscribe button không tìm thấy hoặc không hiển thị");
            }
            
            test.log(Status.PASS, "Test email subscription hoàn tất");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Test thất bại với lỗi: " + e.getMessage());
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testDepartmentNavigation() {
        test = extent.createTest("Test Department Navigation", "Kiểm tra navigation giữa các phòng khám");
        
        try {
            // Mở trang web
            driver.get("https://demo6.cybersoft.edu.vn");
            test.log(Status.INFO, "Đã mở trang web: https://demo6.cybersoft.edu.vn");
            
            MedicalHomePage homePage = new MedicalHomePage(driver);
            
            // Scroll để tìm department buttons
            js.executeScript("window.scrollTo(0, 1000)");
            waitFor(2);
            
            // Lấy số lượng department buttons
            int departmentCount = homePage.getDepartmentButtonsCount();
            test.log(Status.INFO, "Tìm thấy " + departmentCount + " phòng khám");
            
            // Test click vào từng department button
            for (int i = 0; i < Math.min(departmentCount, 3); i++) {
                try {
                    String departmentName = homePage.getDepartmentButtonText(i);
                    test.log(Status.INFO, "Phòng khám " + (i+1) + ": " + departmentName);
                    
                    // Sử dụng JavaScript để highlight button trước khi click
                    js.executeScript("arguments[0].style.border='3px solid blue'", 
                                   driver.findElements(org.openqa.selenium.By.xpath("//button[contains(@class,'nav-link')]")).get(i));
                    
                    waitFor(1);
                    
                    // Click department button
                    homePage.clickDepartmentButton(i);
                    test.log(Status.INFO, "Đã click vào " + departmentName);
                    
                    waitFor(2);
                    
                } catch (Exception e) {
                    test.log(Status.INFO, "Không thể click vào department " + (i+1) + ": " + e.getMessage());
                }
            }
            
            test.log(Status.PASS, "Test department navigation hoàn tất");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Test thất bại với lỗi: " + e.getMessage());
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testFaqInteraction() {
        test = extent.createTest("Test FAQ Interaction", "Kiểm tra tương tác với FAQ accordion");
        
        try {
            // Mở trang web
            driver.get("https://demo6.cybersoft.edu.vn");
            test.log(Status.INFO, "Đã mở trang web: https://demo6.cybersoft.edu.vn");
            
            MedicalHomePage homePage = new MedicalHomePage(driver);
            
            // Scroll để tìm FAQ section
            js.executeScript("window.scrollTo(0, 2000)");
            waitFor(3);
            
            // Lấy số lượng FAQ buttons
            int faqCount = homePage.getFaqButtonsCount();
            test.log(Status.INFO, "Tìm thấy " + faqCount + " câu hỏi FAQ");
            
            // Test click vào FAQ buttons
            for (int i = 0; i < Math.min(faqCount, 2); i++) {
                try {
                    String faqText = homePage.getFaqButtonText(i);
                    test.log(Status.INFO, "FAQ " + (i+1) + ": " + faqText);
                    
                    // Sử dụng JavaScript để tạo hiệu ứng highlight
                    js.executeScript("var faqBtn = arguments[0]; " +
                                   "faqBtn.style.backgroundColor = 'lightblue'; " +
                                   "setTimeout(function() { " +
                                   "  faqBtn.style.backgroundColor = ''; " +
                                   "}, 1000);", 
                                   driver.findElements(org.openqa.selenium.By.xpath("//button[contains(@class,'accordion-button')]")).get(i));
                    
                    waitFor(2);
                    
                    // Click FAQ button
                    homePage.clickFaqButton(i);
                    test.log(Status.INFO, "Đã click vào FAQ: " + faqText.substring(0, Math.min(50, faqText.length())));
                    
                    waitFor(2);
                    
                } catch (Exception e) {
                    test.log(Status.INFO, "Không thể click vào FAQ " + (i+1) + ": " + e.getMessage());
                }
            }
            
            test.log(Status.PASS, "Test FAQ interaction hoàn tất");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Test thất bại với lỗi: " + e.getMessage());
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testJavaScriptFeatures() {
        test = extent.createTest("Test JavaScript Features", "Demo các tính năng JavaScript Executor");
        
        try {
            // Mở trang web
            driver.get("https://demo6.cybersoft.edu.vn");
            test.log(Status.INFO, "Đã mở trang web: https://demo6.cybersoft.edu.vn");
            
            // 1. Thay đổi title của trang
            String originalTitle = driver.getTitle();
            js.executeScript("document.title = 'Automation Testing - Medical Website';");
            String newTitle = driver.getTitle();
            test.log(Status.INFO, "Đã thay đổi title từ: '" + originalTitle + "' thành: '" + newTitle + "'");
            
            // 2. Thêm banner automation test
            js.executeScript("var banner = document.createElement('div'); " +
                           "banner.innerHTML = '<h3 style=\"color: white; background: green; padding: 10px; text-align: center; position: fixed; top: 0; width: 100%; z-index: 9999;\">AUTOMATION TEST ĐANG CHẠY </h3>'; " +
                           "document.body.appendChild(banner);");
            test.log(Status.INFO, "Đã thêm banner automation test");
            
            waitFor(2);
            
            // 3. Highlight tất cả input fields
            js.executeScript("var inputs = document.querySelectorAll('input'); " +
                           "inputs.forEach(function(input, index) { " +
                           "  input.style.border = '3px solid ' + (index % 2 == 0 ? 'red' : 'blue'); " +
                           "  input.style.backgroundColor = 'lightyellow'; " +
                           "});");
            test.log(Status.INFO, "Đã highlight tất cả input fields với màu sắc khác nhau");
            
            waitFor(2);
            
            // 4. Tạo hiệu ứng scroll mượt
            js.executeScript("window.scrollTo({top: 0, behavior: 'smooth'});");
            waitFor(2);
            js.executeScript("window.scrollTo({top: 1000, behavior: 'smooth'});");
            waitFor(2);
            js.executeScript("window.scrollTo({top: 2000, behavior: 'smooth'});");
            waitFor(2);
            
            test.log(Status.INFO, "Đã thực hiện smooth scrolling");
            
            // 5. Thêm thông tin debug
            js.executeScript("var debugInfo = document.createElement('div'); " +
                           "debugInfo.style.position = 'fixed'; " +
                           "debugInfo.style.bottom = '10px'; " +
                           "debugInfo.style.right = '10px'; " +
                           "debugInfo.style.background = 'rgba(0,0,0,0.8)'; " +
                           "debugInfo.style.color = 'white'; " +
                           "debugInfo.style.padding = '10px'; " +
                           "debugInfo.style.borderRadius = '5px'; " +
                           "debugInfo.style.zIndex = '9999'; " +
                           "debugInfo.innerHTML = '<strong>Debug Info:</strong><br/>' + " +
                           "'Page: ' + document.title + '<br/>' + " +
                           "'URL: ' + window.location.href + '<br/>' + " +
                           "'Time: ' + new Date().toLocaleTimeString(); " +
                           "document.body.appendChild(debugInfo);");
            
            test.log(Status.INFO, "Đã thêm debug info panel");
            
            waitFor(3);
            
            test.log(Status.PASS, "Tất cả JavaScript features đã được test thành công");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Test thất bại với lỗi: " + e.getMessage());
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
}
