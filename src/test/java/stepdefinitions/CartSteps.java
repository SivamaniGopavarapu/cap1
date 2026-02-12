package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import pages.CartPage;
import pages.ProductDetailsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CartSteps {

    WebDriver driver;
    ProductDetailsPage productDetailsPage;
    CartPage cartPage;

    @When("user adds product to cart")
    public void user_adds_product_to_cart() {

        driver = DriverSetup.driver;
        productDetailsPage = new ProductDetailsPage(driver);

        productDetailsPage.addProductToCart();
        cartPage = new CartPage(driver);
    }

    @Then("product should be added to cart")
    public void product_should_be_added_to_cart() {

        Assert.assertTrue(
            Integer.parseInt(cartPage.getCartCount()) > 0,
            "Product not added to cart"
        );
    }

    @Then("cart count should be updated")
    public void cart_count_should_be_updated() {

        Assert.assertEquals(
            cartPage.getCartCount(),
            "1",
            "Cart count not updated"
        );
    }

    @When("user removes product from cart")
    public void user_removes_product_from_cart() {

        driver = DriverSetup.driver;
        cartPage = new CartPage(driver);

        cartPage.openCart();
        cartPage.removeProductFromCart();
    }

    @Then("product should be removed from cart")
    public void product_should_be_removed_from_cart() {

        Assert.assertEquals(
            cartPage.getCartCount(),
            "0",
            "Product not removed from cart"
        );
    }

    @Then("cart should be empty")
    public void cart_should_be_empty() {

    	Assert.assertTrue(
                Integer.parseInt(cartPage.getCartCount()) == 0,
                "Cart is not empty"
        );
    }
}
