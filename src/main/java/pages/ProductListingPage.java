package pages;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

import utils.WaitUtils;

public class ProductListingPage {

    WebDriver driver;

    // Product results
    By products =
        By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']");

    // Filters
    By priceFilter = By.xpath("(//ul[@id='filter-p_36']//li//a)[1]");
	By brandFilter = By.xpath("(//ul[@id='filter-p_123']//li//a)[1]");
	By clearFilter = By.xpath("//span[text()='Clear']");
	

    public ProductListingPage(WebDriver driver) {
        this.driver = driver;
    }

    // Wait & fetch products
    public int getProductCount() {
        WaitUtils.waitForElements(driver, products, 10);
        List<WebElement> productList = driver.findElements(products);
        return productList.size();
    }

    // Apply price filter
    public void applyPriceFilter() {
//        WaitUtils.waitForElementVisible(driver, priceFilter, 10).click();

        WebElement priceElement =
                WaitUtils.waitForElementVisible(driver, priceFilter, 15);

        // Scroll into view
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", priceElement);

        // JS Click
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", priceElement);
    }

    // Apply brand filter
    public void applyBrandFilter() {
        WaitUtils.waitForElementVisible(driver, brandFilter, 10).click();
    }

    // Clear filters
    public void clearAllFilters() {
        try {
            WaitUtils.waitForElementVisible(driver, clearFilter, 5).click();
        } catch (Exception e) {
            // Ignore if clear filter not present
        }
    }
}
