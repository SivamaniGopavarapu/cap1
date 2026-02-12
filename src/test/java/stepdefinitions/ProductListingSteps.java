package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductListingPage;
import pages.SearchPage;

public class ProductListingSteps  {

    WebDriver driver;
    ProductListingPage productListingPage;
    SearchPage searchPage;
    int initialCount;

    @Then("multiple products should be displayed")
    public void multiple_products_should_be_displayed() {
        driver = DriverSetup.driver;
        searchPage = new SearchPage(driver);
        productListingPage = new ProductListingPage(driver);

        Assert.assertTrue(searchPage.isProductsListed(), "No products displayed");

    }
    
    
    
    @When("user applies price filter")
    public void user_applies_price_filter() throws InterruptedException {
    	Thread.sleep(30000);
    	
        driver = DriverSetup.driver;
        searchPage = new SearchPage(driver);
        productListingPage = new ProductListingPage(driver);
        
        //initialCount = productListingPage.getProductCount();
        productListingPage.applyPriceFilter();
    }

    @When("user applies brand filter")
    public void user_applies_brand_filter() {
        driver = DriverSetup.driver;
        searchPage = new SearchPage(driver);
        productListingPage = new ProductListingPage(driver);

        //initialCount = productListingPage.getProductCount();
        productListingPage.applyBrandFilter();
    }

    @Then("filtered results should be displayed")
    public void filtered_results_should_be_displayed() {
    	
//        int filteredCount = productListingPage.isProductsListed();
//        Assert.assertTrue(filteredCount > 0, "Filtered results not displayed");
//        
    	
        searchPage = new SearchPage(driver);
        Assert.assertTrue(searchPage.isProductsListed(),"Filtered results not displayed");
    }

    @When("user clears all filters")
    public void user_clears_all_filters() {
    	driver = DriverSetup.driver;
        productListingPage = new ProductListingPage(driver);
        productListingPage.clearAllFilters();

    }

    @Then("product results should be reset")
    public void product_results_should_be_reset() {
    	searchPage = new SearchPage(driver);
        Assert.assertTrue(searchPage.isProductsListed(),"Results not reset after clearing filters");

    }
}
