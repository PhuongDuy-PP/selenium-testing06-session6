package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class HomePage {
    private WebDriver driver;
    
    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    // Locators
    @FindBy(xpath = "//h1[contains(text(),'Welcome')]")
    private WebElement welcomeTitle;
    
    @FindBy(xpath = "//button[contains(text(),'Logout')]")
    private WebElement logoutButton;
    
    @FindBy(xpath = "//nav//a")
    private List<WebElement> navigationLinks;
    
    @FindBy(xpath = "//div[@class='container']")
    private WebElement mainContainer;
    
    @FindBy(xpath = "//footer")
    private WebElement footer;
    
    // Methods
    public boolean isWelcomeTitleDisplayed() {
        try {
            return welcomeTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getWelcomeTitle() {
        return welcomeTitle.getText();
    }
    
    public void clickLogout() {
        if (logoutButton.isDisplayed()) {
            logoutButton.click();
        }
    }
    
    public boolean isLogoutButtonDisplayed() {
        try {
            return logoutButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public int getNavigationLinksCount() {
        return navigationLinks.size();
    }
    
    public List<String> getNavigationLinksText() {
        return navigationLinks.stream()
                .map(WebElement::getText)
                .toList();
    }
    
    public boolean isMainContainerDisplayed() {
        try {
            return mainContainer.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isFooterDisplayed() {
        try {
            return footer.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
