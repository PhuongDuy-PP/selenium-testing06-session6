package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class MedicalHomePage {
    private WebDriver driver;
    
    // Constructor
    public MedicalHomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    // Locators cho Medical Website
    @FindBy(className = "search-input")
    private WebElement searchInput;
    
    @FindBy(name = "email")
    private WebElement emailInput;
    
    @FindBy(xpath = "//button[contains(text(),'SUBSCRIBE')]")
    private WebElement subscribeButton;
    
    @FindBy(xpath = "//button[contains(@class,'nav-link')]")
    private List<WebElement> departmentButtons;
    
    @FindBy(xpath = "//button[contains(@class,'accordion-button')]")
    private List<WebElement> faqButtons;
    
    // Methods
    public void enterSearchText(String searchText) {
        searchInput.clear();
        searchInput.sendKeys(searchText);
    }
    
    public void enterEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
    }
    
    public void clickSubscribe() {
        subscribeButton.click();
    }
    
    public boolean isSearchInputDisplayed() {
        try {
            return searchInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isEmailInputDisplayed() {
        try {
            return emailInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isSubscribeButtonDisplayed() {
        try {
            return subscribeButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public int getDepartmentButtonsCount() {
        return departmentButtons.size();
    }
    
    public void clickDepartmentButton(int index) {
        if (index < departmentButtons.size()) {
            departmentButtons.get(index).click();
        }
    }
    
    public String getDepartmentButtonText(int index) {
        if (index < departmentButtons.size()) {
            return departmentButtons.get(index).getText();
        }
        return "";
    }
    
    public int getFaqButtonsCount() {
        return faqButtons.size();
    }
    
    public void clickFaqButton(int index) {
        if (index < faqButtons.size()) {
            faqButtons.get(index).click();
        }
    }
    
    public String getFaqButtonText(int index) {
        if (index < faqButtons.size()) {
            return faqButtons.get(index).getText();
        }
        return "";
    }
    
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
