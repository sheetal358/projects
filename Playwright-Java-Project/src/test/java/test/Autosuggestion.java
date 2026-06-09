package test;


import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Autosuggestion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Playwright pw = Playwright.create();
		BrowserType bt = pw.chromium();
		Browser browser = bt.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page = browser.newPage();		
		page.navigate("https://www.google.com");
		page.locator("xpath= //textarea[@title='Search']").fill("iphone");
		Locator lists = page.locator("xpath =//ul[@role='listbox']/li");
		
		System.out.println(lists.count());
		
		for(int i=0; i< lists.count();i++) {
			String text = lists.nth(i).innerText();
			if(text.contains("iphone 14")) {
				lists.nth(i).click();
				break;
			}
		}
		
		page.close();
		browser.close();

	}

}
