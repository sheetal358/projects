package test;

import java.util.regex.Pattern;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class LoginLogout {

	public static void main(String[] args) {
		Playwright pw = Playwright.create();
		BrowserType bt = pw.chromium();
		Browser browser = bt.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page = browser.newPage();		
		
		try {
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		PlaywrightAssertions.assertThat(page).hasTitle("Learn Automation Courses");
		
		//page.locator("#email1").fill("admin@email.com");
		//page.locator("xpath=//input[@name ='email1']").fill("admin@email.com");
		//page.locator("css=input[name ='email1']").fill("admin@email.com");
		page.getByPlaceholder("Enter Email").fill("admin@email.com");
		
		page.getByPlaceholder("Enter Password").fill("admin@123");
//		page.locator("#password1").fill("admin@email.com");
	
		//page.getByText("Sign in").click(); - it is failing bcz it is able to find more than 1 ele
		//page.locator("button:has-text('Sign in')").click();
		//page.getByText("Sign in").nth(1).click();
		page.getByText("Sign in").last().click();
		
		//page.waitForTimeout();

		PlaywrightAssertions.assertThat(page.locator(".welcomeMessage")).containsText("Welcome");
		
		page.getByAltText("menu").click();
		
		page.getByText("Sign out").click();
		
		PlaywrightAssertions.assertThat(page).hasURL(Pattern.compile("login"));



		} finally {
			page.close();
			browser.close();
			pw.close();
		}
	
	}

}