package com.practice.utility;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.firefox.*;
import org.openqa.selenium.ie.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserFactory {
	public static WebDriver startApplication(WebDriver driver, String browserName, String appUrl) {
		if(browserName.equals("Chrome")) {
			ChromeOptions op = new ChromeOptions();
			op.addArguments("--remote-allow-origins=*");
			WebDriverManager.chromedriver().setup();
		    driver = new ChromeDriver(op);
		}
		else if(browserName.equals("Firefox")) {
			WebDriverManager.firefoxdriver().setup();
		    driver = new FirefoxDriver();
		}
		else if(browserName.equals("IE")) {
			WebDriverManager.iedriver().setup();
		    driver = new InternetExplorerDriver();
		}
		else {
			System.out.println("We do not support this browser.");
		}
		
		driver.manage().window().maximize();
		driver.get(appUrl);
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		return driver;
	}

	public static void quitBrowser(WebDriver driver) {
		driver.quit();
		
	}

	public static WebDriver startApplication1(WebDriver driver, String browser, String url) {
		// TODO Auto-generated method stub
		return null;
	}
}
