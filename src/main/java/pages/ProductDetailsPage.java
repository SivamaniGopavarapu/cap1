package pages;

import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class ProductDetailsPage {

	WebDriver driver;
	
	By productTitle = By.id("productTitle");
	By productPrice = By.xpath("//div[@id='corePriceDisplay_desktop_feature_div']//span[@class='a-price-whole']");
	By productImage = By.xpath("//div[@id='imageBlock']//img[@id='landingImage']");
	By productDescription = By.id("feature-bullets");
	
	public ProductDetailsPage(WebDriver driver) {
		this.driver = driver;
		
	}
	
	
	public boolean isProductDetailsPageDisplayed() {
		return WaitUtils.waitForElementVisible(driver, productTitle, 15).isDisplayed();
		
	}
	
	public boolean isProductTitleDisplayed() {
		return WaitUtils.waitForElementVisible(driver, productTitle, 10).isDisplayed();
		
	}
	
	public boolean isProductPriceDisplayed() {
		return WaitUtils.waitForElementVisible(driver, productPrice, 10).isDisplayed();
		
	}
	
	public boolean isProductImageDisplayed() {
		return WaitUtils.waitForElementVisible(driver, productImage, 10).isDisplayed();
		
	}
	
	public boolean isProductDescriptionDisplayed() {
		return WaitUtils.waitForElementVisible(driver, productDescription, 10).isDisplayed();
		
	}
	
	
	By addToCartButton = By.xpath("(//input[@id='add-to-cart-button' and @type = 'submit'])[2]");
//	By buyingOptions = By.id("buybox-see-all-buying-choices");
//
//	public void addProductToCart() {
//
//	    // Wait until product page fully loaded
//	    WaitUtils.waitForElementVisible(driver, productTitle, 15);
//
//	    // Scroll down (Amazon loads lazily)
//	    JavascriptExecutor js = (JavascriptExecutor) driver;
//	    js.executeScript("window.scrollBy(0,500)");
//
//	    try {
//	        // Try normal Add to Cart
//	        WaitUtils.waitForElementVisible(driver, addToCartButton, 10).click();
//	    } 
//	    catch (Exception e) {
//
//	        // If Add to Cart not available, try Buying Options
//	        try {
//	            WaitUtils.waitForElementVisible(driver, buyingOptions, 5).click();
//	            WaitUtils.waitForElementVisible(driver, addToCartButton, 10).click();
//	        } 
//	        catch (Exception ex) {
//	            throw new RuntimeException("Add to Cart not available for this product");
//	        }
//	    }
//	}
	
	public void addProductToCart() {
	    WaitUtils.waitForElementVisible(driver, addToCartButton, 10).click();
	}

}
