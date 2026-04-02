package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FacebookHomePage {
	
	public FacebookHomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="email")
	private WebElement userName;
	
	@FindBy(name="pass")
	private WebElement password;
	
	@FindBy(xpath="//button[@data-testid='royal-login-button']")
	private WebElement loginButton;
	
	public WebElement getUserName() {
		return this.userName;
	}
	public WebElement getPassword() {
		return this.password;
	}
	public WebElement getLoginButton() {
		return this.loginButton;
	}

}
