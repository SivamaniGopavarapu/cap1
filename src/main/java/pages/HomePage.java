package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class HomePage {
	WebDriver driver;
	
	//locators
	By searchBox = By.id("twotabsearchtextbox");
	By searchButton = By.id("nav-search-submit-button");
	By categoryMenu = By.id("nav-hamburger-menu");
	By bannerSection = By.id("gw-desktop-herotator");
	
	//popup
	By locationPopup = By.id("glow-ingress-block");
	
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		
	}
	
	public boolean isHomePageDisplayed() {
		WaitUtils.waitForElementVisible(driver, searchBox, 15);
		return driver.getCurrentUrl().contains("amazon");//.getTitle().contains("Amazon");
		
	}
	
	
	public void locationPopupHandle() {
		try {
			WaitUtils.waitForElementVisible(driver, locationPopup, 5).click();
			
		}
		catch(Exception e) {
			System.out.print("No location Popup");
		
		}
	}
	
	public void searchProduct(String product) {
		WaitUtils.waitForElementVisible(driver, searchBox, 10).clear();
        driver.findElement(searchBox).sendKeys(product);

        WaitUtils.waitForElementVisible(driver, searchButton, 10).click();
       
    }
	
	public boolean isSearchBoxDisplayed() {
		return WaitUtils.waitForElementVisible(driver, searchBox, 10)
                .isDisplayed();
		
	}
	
	public boolean isCategoryMenuDisplayed() {
		return WaitUtils.waitForElementVisible(driver, categoryMenu, 10)
                .isDisplayed();
		
	}
	
	public boolean isBannersAndDealsDisplayed() {
		return WaitUtils.waitForElementVisible(driver, bannerSection, 10)
                .isDisplayed();
		
	}
}
