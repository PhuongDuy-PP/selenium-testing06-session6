package tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected JavascriptExecutor js;
    protected static ExtentReports extent;
    protected ExtentTest test;
    
    @BeforeClass
    public void setupExtentReports() {
        // Tạo ExtentReports instance
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-output/ExtentReport.html");
        sparkReporter.config().setDocumentTitle("Automation Test Report");
        sparkReporter.config().setReportName("Selenium Test Results");
        
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("Browser", "Chrome");
    }
    
    @BeforeMethod
    public void setUp() {
        // Setup WebDriver
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // Khởi tạo JavascriptExecutor
        js = (JavascriptExecutor) driver;
    }
    
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    @AfterClass
    public void tearDownExtentReports() {
        if (extent != null) {
            extent.flush();
        }
    }
    
    // Utility method để scroll xuống cuối trang
    protected void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
    
    // Utility method để scroll đến element
    protected void scrollToElement(String xpath) {
        js.executeScript("arguments[0].scrollIntoView(true);", 
                        driver.findElement(org.openqa.selenium.By.xpath(xpath)));
    }
    
    // Utility method để highlight element
    protected void highlightElement(String xpath) {
        js.executeScript("arguments[0].style.border='3px solid red'", 
                        driver.findElement(org.openqa.selenium.By.xpath(xpath)));
    }
    
    // Utility method để wait một chút
    protected void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
