package com.practice.testcases;

import org.testng.annotations.Test;
import com.practice.pages.BaseTest;
import com.practice.pages.LoginPage;

public class LoginTest extends BaseTest{
	String fileName = System.getProperty("user.dir")+"\\TestData\\TestData.xlsx";
	@Test
	public void verifyLogin() {
		LoginPage login = new LoginPage(driver);
		String username ="test123";
		String password = "test123";
		
		login.loginPortal(username, password);
	}
}
