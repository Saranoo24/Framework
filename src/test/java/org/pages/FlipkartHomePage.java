package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FlipkartHomePage {
	public FlipkartHomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@placeholder='Search for Products, Brands and More']")
	private WebElement searchBar;
	
	@FindBy(xpath ="//button[@type='submit']")
	private WebElement searchButtonSubmit;
	
	public WebElement getSearchBar() {
		return this.searchBar;
	}
	public WebElement getSearchButtonSubmit() {
		return this.searchButtonSubmit;
	
	}	
}




