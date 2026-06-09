package test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class VerifyTextMessages {

	public static void main(String[] args) {
		Playwright pw = Playwright.create();
		BrowserType bt = pw.chromium();
		Browser browser = bt.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page = browser.newPage();		
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		page.locator("xpath=//button[@class='submit-btn']").click();
		String expected = "Email and Password is required";
		
		String actual = page.locator(".errorIcon").textContent();
		//String actual = page.locator(".errorIcon").innerText();
		//String actual = (String)page.evaluate("document.getElementByClassName('errorIcon')[0].textContent");
		
		PlaywrightAssertions.assertThat(page.locator(".errorMessage")).containsText(expected);
		
		page.close();
		browser.close();

		
	}

}
