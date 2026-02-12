package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import utils.WaitUtils;

public class SortingPage {
	WebDriver driver;
	
	By sortDropdown = By.id("s-result-sort-select");
	
	public SortingPage(WebDriver driver) {
		this.driver = driver;
		
	}
	
	public void sortBy(String sortOption) {
		WaitUtils.waitForElementVisible(driver, sortDropdown, 10);
		Select select = new Select(driver.findElement(sortDropdown));
		select.selectByVisibleText(sortOption);
		
	}
	
	public boolean isSortDropdownDisplayed() {
		return driver.findElement(sortDropdown).isDisplayed();
		
	}

}
