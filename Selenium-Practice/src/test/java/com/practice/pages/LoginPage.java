package com.practice.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="loginlabel") WebElement loginClick;
	@FindBy(id="user_login") WebElement uname;
	@FindBy(id="user_pass") WebElement pass;
	@FindBy(name="wp-submit") WebElement loginButton;
	
	@FindBy(id="gk-login-toggle") WebElement logoutImage;
	@FindBy(xpath="//a[contains(text(),'Logout')]") WebElement logoutButton;
	
	public void loginPortal(String username, String password) {
		loginClick.click();
		uname.sendKeys(username);
		pass.sendKeys(password);
		loginButton.click();
	}

	public void logout() {
		logoutImage.click();
		logoutButton.click();
		
	}
}
