package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class AmazonHomePage {
	public AmazonHomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@placeholder='Search Amazon.in']")
	private WebElement searchBar;
	
	@FindBy(id="nav-search-submit-button")
	private WebElement searchButtonSubmit;
	
	public WebElement getSearchBar() {
		return this.searchBar;
	}
	public WebElement getSearchButtonSubmit() {
		return this.searchButtonSubmit;
	
	}	
}

