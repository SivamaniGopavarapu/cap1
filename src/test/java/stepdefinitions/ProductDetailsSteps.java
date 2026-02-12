package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import pages.ProductDetailsPage;
import pages.SearchPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductDetailsSteps {

    WebDriver driver;
    SearchPage searchPage;
    ProductDetailsPage productDetailsPage;

    @When("user opens a product")
    public void user_opens_a_product() {

        driver = DriverSetup.driver;
        searchPage = new SearchPage(driver);

        searchPage.openFirstProduct();
        productDetailsPage = new ProductDetailsPage(driver);
    }

    @Then("product details page should be displayed")
    public void product_details_page_should_be_displayed() {
        Assert.assertTrue(productDetailsPage.isProductDetailsPageDisplayed(),
            "Product details page not displayed"
        );
    }

    @Then("product title should be displayed")
    public void product_title_should_be_displayed() {
        Assert.assertTrue(productDetailsPage.isProductTitleDisplayed(),
            "Product title not displayed"
        );
    }

    @Then("product price should be displayed")
    public void product_price_should_be_displayed() {
        Assert.assertTrue(productDetailsPage.isProductPriceDisplayed(),
            "Product price not displayed"
        );
    }

    @Then("product images should be displayed")
    public void product_images_should_be_displayed() {
        Assert.assertTrue(productDetailsPage.isProductImageDisplayed(),
            "Product image not displayed"
        );
    }

    @Then("product description section should be visible")
    public void product_description_section_should_be_visible() {
        Assert.assertTrue(productDetailsPage.isProductDescriptionDisplayed(),
            "Product description not visible"
        );
    }
}
