package tests;

import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;

public class ExploreWebsiteTest extends BaseTest {
    
    @Test
    public void exploreWebsite() {
        test = extent.createTest("Explore Website Structure", "Khám phá cấu trúc của website demo6.cybersoft.edu.vn");
        
        try {
            // Mở trang web
            driver.get("https://demo6.cybersoft.edu.vn");
            test.log(Status.INFO, "Đã mở trang web: https://demo6.cybersoft.edu.vn");
            
            // Chờ trang load
            waitFor(3);
            
            // Lấy title của trang
            String pageTitle = driver.getTitle();
            test.log(Status.INFO, "Title trang: " + pageTitle);
            
            // Lấy URL hiện tại
            String currentUrl = driver.getCurrentUrl();
            test.log(Status.INFO, "URL hiện tại: " + currentUrl);
            
            // Tìm tất cả input fields
            List<WebElement> inputFields = driver.findElements(By.tagName("input"));
            test.log(Status.INFO, "Số lượng input fields: " + inputFields.size());
            
            for (int i = 0; i < inputFields.size(); i++) {
                WebElement input = inputFields.get(i);
                String id = input.getAttribute("id");
                String name = input.getAttribute("name");
                String type = input.getAttribute("type");
                String placeholder = input.getAttribute("placeholder");
                
                test.log(Status.INFO, String.format("Input %d - ID: %s, Name: %s, Type: %s, Placeholder: %s", 
                                                  i+1, id, name, type, placeholder));
            }
            
            // Tìm tất cả buttons
            List<WebElement> buttons = driver.findElements(By.tagName("button"));
            test.log(Status.INFO, "Số lượng buttons: " + buttons.size());
            
            for (int i = 0; i < buttons.size(); i++) {
                WebElement button = buttons.get(i);
                String id = button.getAttribute("id");
                String className = button.getAttribute("class");
                String text = button.getText();
                
                test.log(Status.INFO, String.format("Button %d - ID: %s, Class: %s, Text: %s", 
                                                   i+1, id, className, text));
            }
            
            // Tìm forms
            List<WebElement> forms = driver.findElements(By.tagName("form"));
            test.log(Status.INFO, "Số lượng forms: " + forms.size());
            
            // Highlight tất cả input fields
            for (WebElement input : inputFields) {
                try {
                    js.executeScript("arguments[0].style.border='3px solid red'", input);
                } catch (Exception e) {
                    // Ignore if element not interactable
                }
            }
            
            // Highlight tất cả buttons
            for (WebElement button : buttons) {
                try {
                    js.executeScript("arguments[0].style.border='3px solid blue'", button);
                } catch (Exception e) {
                    // Ignore if element not interactable
                }
            }
            
            waitFor(5);
            
            // Lấy toàn bộ HTML của trang để debug
            String pageSource = driver.getPageSource();
            test.log(Status.INFO, "Page source length: " + pageSource.length());
            
            // Log một phần HTML để debug
            if (pageSource.length() > 1000) {
                test.log(Status.INFO, "First 1000 chars of HTML: " + pageSource.substring(0, 1000));
            }
            
            test.log(Status.PASS, "Đã khám phá thành công cấu trúc website");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Lỗi khi khám phá website: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
