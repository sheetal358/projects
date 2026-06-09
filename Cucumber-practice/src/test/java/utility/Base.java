package utility;

public class Base {
	WebDriver driver;
	
	public void getUrl() {
		driver.get("..");
	}
	
	public void quitBrowser() {
		driver.quit();
	}
	
	public WebDriver setDriver(String browser) {
		if(browser.equals("chrome")) {
			driver.chromeDriver.setup();
		}
		else {}
		return driver;
	}
	
}
