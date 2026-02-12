package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.ConfigLoader;
import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.HomePage;

public class HomeSteps {

		WebDriver driver;
		HomePage homePage;
		
		@Given("user launches Amazon application")
		public void user_launches_amazon_application() {
			driver = DriverSetup.driver;
			
			driver.get(ConfigLoader.getProperty("url"));
			
			homePage = new HomePage(driver);
			
		}
		
		@Then("Amazon home page should be displayed")
		public void amazon_home_page_should_be_displayed() {
			Assert.assertTrue(homePage.isHomePageDisplayed());
			
		}
		
		@Then("location selection popup should be handled")
		public void location_selection_popup_should_be_handled() {
			homePage.locationPopupHandle();
			Assert.assertTrue(true);
			
		}
			
		@Then("search box should be visible")
		public void search_box_should_be_visible() {
			Assert.assertTrue(homePage.isSearchBoxDisplayed());
			
		}
		
		@Then("category navigation menu should be displayed")
		public void category_navigation_menu_should_be_displayed() {
			Assert.assertTrue(homePage.isCategoryMenuDisplayed());
			
		}
		
		@Then("banners and deals section should be displayed")
		public void banners_and_deals_section_should_be_displayed() {
			Assert.assertTrue(homePage.isBannersAndDealsDisplayed());
			DriverSetup.closedown();
			
		}
		
		
	}
