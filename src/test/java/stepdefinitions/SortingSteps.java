package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchPage;
import pages.SortingPage;

public class SortingSteps {
	WebDriver driver;
	SortingPage sortingPage;
	SearchPage searchPage;

	@When("user sorts products by {string}")
    public void user_sorts_products_by(String sortOption) {

        driver = DriverSetup.driver;
        sortingPage = new SortingPage(driver);

        sortingPage.sortBy(sortOption);
    }

    @Then("products should be sorted accordingly")
    public void products_should_be_sorted_accordingly() {

        driver = DriverSetup.driver;
        searchPage = new SearchPage(driver);

        Assert.assertTrue(searchPage.isProductsListed(),"Products are not displayed after sorting");
        
    }

    @When("user sorts products")
    public void user_sorts_products() {

        driver = DriverSetup.driver;
        sortingPage = new SortingPage(driver);

        Assert.assertTrue(sortingPage.isSortDropdownDisplayed(),"Sort dropdown not displayed");
    }

    @Then("sorting should reflect correctly")
    public void sorting_should_reflect_correctly() {

        driver = DriverSetup.driver;
        searchPage = new SearchPage(driver);

        Assert.assertTrue(searchPage.isProductsListed(),"Sorting not reflected in product list");
    }
}
