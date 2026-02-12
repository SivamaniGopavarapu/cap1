package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.WaitUtils;



public class SearchPage {
	
	WebDriver driver;
	
	//By searchResults = By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']");
	By searchResults = By.xpath("//div[@data-cy='title-recipe']");
	By searchKeyword = By.xpath("//div[contains(@class,'s-breadcrumb-header-text')]//span[contains(@class,'a-color-state')]");
	//By noResultsMessage = By.xpath("//*[contains(text(),'No results')]");
	By invalidSearch = By.xpath("//span[contains(text(),'Check each product page')]");
	public SearchPage(WebDriver driver) {
		this.driver = driver;
	
	}
	
	public boolean isSearchResultsDisplayed() {
		WaitUtils.waitForElements(driver, searchResults, 10);
		return driver.findElements(searchResults).size() > 0;
	
	}
	
	
	
	
	public List<WebElement> getAllProducts() {
		WaitUtils.waitForElements(driver, searchResults, 10);
		return driver.findElements(searchResults);
		
	}
	
	public boolean isProductsListed() {
		WaitUtils.waitForElements(driver, searchResults, 10);
		return getAllProducts().size() > 0;
		
	}
	
	public String getKeyword() {
		return WaitUtils.waitForElementVisible(driver, searchKeyword, 10).getText();
		
	}
	

//	public boolean isSearchPageLoaded() {
//	    // Just check URL changed to search
//	    return driver.getCurrentUrl().contains("k=");
//	}
	
	public boolean isSearchResultsDisplayedForInvalid() {
		WaitUtils.waitForElements(driver, invalidSearch, 10);
		return driver.findElements(invalidSearch).size() > 0;
	
	}
	
	public List<WebElement> getAllProductsForInvalid() {
		WaitUtils.waitForElements(driver, invalidSearch, 10);
		return driver.findElements(invalidSearch);
		
	}
	
	public boolean isProductsListedForInvalid() {
		WaitUtils.waitForElements(driver, invalidSearch, 10);
		return getAllProducts().size() > 0;
		
	}
	
	
	public void openFirstProduct() {

	    WaitUtils.waitForElements(driver, searchResults, 15);

	    //String currentWindow = driver.getWindowHandle();

	    // Click first product
	    driver.findElements(searchResults).get(0).click();

	    // Switch ONLY if new window opens
	    for (String window : driver.getWindowHandles()) {
	            driver.switchTo().window(window);
	            
	        }
	    }
		
		
}
