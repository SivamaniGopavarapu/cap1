package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import pages.SearchPage;

public class SearchSteps {
	
	WebDriver driver;
	HomePage homePage;
	SearchPage searchPage;

	String searchedProduct;

	
	@When("user searches for {string}")
	public void user_searches_for(String product) {
		driver = DriverSetup.driver;
		homePage = new HomePage(driver);
		
		searchedProduct = product;
		
		
		homePage.searchProduct(product);
		searchPage = new SearchPage(driver); 
		
	}
	
	@Then("search results page should be displayed")
    public void search_results_page_should_be_displayed() {
        Assert.assertTrue(searchPage.isSearchResultsDisplayed(),
                "Search results are not displayed");
    
	}
	
	@Then("search results page should be displayed for invalid keyword")
	public void search_results_page_should_be_displayed_for_invalid_keyword() {
		Assert.assertTrue(
		        searchPage.isSearchResultsDisplayed(),
		        "Search results page did not load"
		    );
	}
	
	
	@Then("search results page should be displayed for invalid")
    public void search_results_page_should_be_displayed_for_invalid() {
        Assert.assertTrue(searchPage.isSearchResultsDisplayedForInvalid(),
                "Search results are not displayed");
    
	}


    @Then("products should be listed based on search keyword")
    public void products_should_be_listed_based_on_search_keyword() {
        Assert.assertTrue(searchPage.isProductsListed(),
                "No products listed for the search keyword");
        
        Assert.assertEquals(searchPage.getKeyword(), '"'+searchedProduct+'"',
                "Search results failed"
            );
    
    }
	
	

}
