package test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class Registration {

	public static void main(String[] args) {
		Playwright pw = Playwright.create();
		BrowserType bType = pw.chromium();
		Browser browser = bType.launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page = browser.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/signup");
		
		PlaywrightAssertions.assertThat(page).hasTitle("Learn Automation Courses");
		PlaywrightAssertions.assertThat(page.locator(".submit-btn")).isDisabled();
		
		page.getByPlaceholder("Name").fill("admin112efe3");
		page.getByPlaceholder("Email").fill("admin"+System.currentTimeMillis()+"@gmail.com");
		page.getByPlaceholder("Password").fill("admin@123");
		
		page.pause();

		PlaywrightAssertions.assertThat(page.locator("xpath=//label[text()='Selenium']/preceding-sibling::div/input")).not().isChecked();
		page.locator("xpath=//label[text()='Selenium']/preceding-sibling::div/input").click();
		
		PlaywrightAssertions.assertThat(page.locator("xpath=//label[text()='Selenium']/preceding-sibling::div/input")).isChecked();

		page.locator("xpath=//label[text()='Female']/preceding-sibling::input").click();
		

		PlaywrightAssertions.assertThat(page.locator("xpath=//label[text()='Selenium']/preceding-sibling::div/input")).isChecked();

		page.locator("#state").selectOption("Bihar");
		
		String hobbies[] = {"Playing","Reading"};

		page.locator("#hobbies").selectOption(hobbies);
		
		PlaywrightAssertions.assertThat(page.locator(".submit-btn")).isEnabled();
		
		page.locator(".submit-btn").click();

		
		
		
		
		
		

	}

}
