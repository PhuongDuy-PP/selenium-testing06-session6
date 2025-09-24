package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;

public class SimpleWebExploreTest extends BaseTest {
    
    @Test
    public void exploreWebsiteSimple() {
        try {
            // Mở trang web
            driver.get("https://demo6.cybersoft.edu.vn");
            System.out.println("✅ Đã mở website: https://demo6.cybersoft.edu.vn");
            
            // Chờ trang load
            waitFor(3);
            
            // Lấy thông tin cơ bản
            String pageTitle = driver.getTitle();
            String currentUrl = driver.getCurrentUrl();
            
            System.out.println("📄 Title: " + pageTitle);
            System.out.println("🔗 URL: " + currentUrl);
            
            // Tìm tất cả input fields
            List<WebElement> inputFields = driver.findElements(By.tagName("input"));
            System.out.println("🔍 Tìm thấy " + inputFields.size() + " input fields:");
            
            for (int i = 0; i < inputFields.size(); i++) {
                WebElement input = inputFields.get(i);
                String id = input.getAttribute("id");
                String name = input.getAttribute("name");
                String type = input.getAttribute("type");
                String placeholder = input.getAttribute("placeholder");
                String className = input.getAttribute("class");
                
                System.out.println(String.format("  Input %d:", i+1));
                System.out.println(String.format("    - ID: '%s'", id));
                System.out.println(String.format("    - Name: '%s'", name));
                System.out.println(String.format("    - Type: '%s'", type));
                System.out.println(String.format("    - Class: '%s'", className));
                System.out.println(String.format("    - Placeholder: '%s'", placeholder));
                System.out.println("    ---");
            }
            
            // Tìm tất cả buttons
            List<WebElement> buttons = driver.findElements(By.tagName("button"));
            System.out.println("🔘 Tìm thấy " + buttons.size() + " buttons:");
            
            for (int i = 0; i < buttons.size(); i++) {
                WebElement button = buttons.get(i);
                String id = button.getAttribute("id");
                String className = button.getAttribute("class");
                String text = button.getText();
                String type = button.getAttribute("type");
                
                System.out.println(String.format("  Button %d:", i+1));
                System.out.println(String.format("    - ID: '%s'", id));
                System.out.println(String.format("    - Text: '%s'", text));
                System.out.println(String.format("    - Type: '%s'", type));
                System.out.println(String.format("    - Class: '%s'", className));
                System.out.println("    ---");
            }
            
            // Tìm elements có thể là login form
            List<WebElement> formsWithLogin = driver.findElements(By.xpath("//*[contains(@class,'login') or contains(@id,'login')]"));
            System.out.println("🔐 Tìm thấy " + formsWithLogin.size() + " elements có chữ 'login':");
            
            for (WebElement element : formsWithLogin) {
                System.out.println("    - Tag: " + element.getTagName() + 
                                 ", ID: '" + element.getAttribute("id") + 
                                 "', Class: '" + element.getAttribute("class") + "'");
            }
            
            // Tìm tất cả links
            List<WebElement> links = driver.findElements(By.tagName("a"));
            System.out.println("🔗 Tìm thấy " + links.size() + " links đầu tiên:");
            
            for (int i = 0; i < Math.min(links.size(), 5); i++) {
                WebElement link = links.get(i);
                String href = link.getAttribute("href");
                String text = link.getText();
                
                if (text != null && !text.trim().isEmpty()) {
                    System.out.println("    - Link: '" + text + "' -> " + href);
                }
            }
            
            // Lấy một phần source code để xem
            String pageSource = driver.getPageSource();
            System.out.println("📝 Page source length: " + pageSource.length());
            
            // Tìm kiếm form fields bằng nhiều cách khác
            List<WebElement> inputsByType = driver.findElements(By.xpath("//input[@type='text' or @type='email' or @type='password']"));
            System.out.println("🔐 Input fields (text/email/password): " + inputsByType.size());
            
            for (WebElement input : inputsByType) {
                String outerHTML = (String) js.executeScript("return arguments[0].outerHTML;", input);
                System.out.println("    - " + outerHTML);
            }
            
            System.out.println("✅ Khám phá website hoàn tất!");
            
        } catch (Exception e) {
            System.out.println("❌ Lỗi: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
