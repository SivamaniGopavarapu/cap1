package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class CartPage {

    WebDriver driver;

    // Cart locators
    By cartCount = By.id("nav-cart-count");
    By goToCart = By.id("nav-cart");
    By deleteButton = By.xpath("//input[@value='Delete']");
    By emptyCartMessage = By.cssSelector("div.sc-your-amazon-cart-is-empty");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getCartCount() {
        return WaitUtils.waitForElementVisible(driver, cartCount, 10)
                .getText();
        
    }

    public void openCart() {
        WaitUtils.waitForElementVisible(driver, goToCart, 10).click();
        
    }

    public void removeProductFromCart() {
        WaitUtils.waitForElementVisible(driver, deleteButton, 10).click();
        
    }

    public boolean isCartEmpty() {
        return WaitUtils.waitForElementVisible(driver, emptyCartMessage, 10)
                .isDisplayed();
        
    }
}
