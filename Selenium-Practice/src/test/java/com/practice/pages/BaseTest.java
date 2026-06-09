package com.practice.pages;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import com.practice.utility.BrowserFactory;
import com.practice.utility.ConfigureDataProvider;


public class BaseTest {

	public WebDriver driver;
	public ConfigureDataProvider config  = new ConfigureDataProvider();;
	
	@BeforeClass
	public void setUp() {
		driver = BrowserFactory.startApplication(driver, config.getBrowser(), config.getUrl());
	}
	
	@AfterClass
	public void tearDown() {
		BrowserFactory.quitBrowser(driver);
		}
	
	public void captureScreenshot(WebDriver driver, String testName) throws IOException {
		TakesScreenshot ss = (TakesScreenshot)driver;
		
		File src = ss.getScreenshotAs(OutputType.FILE);
		File srcFile = new File("."+"//Screenshots//"+testName+".png");
		
		FileUtils.copyFile(src, srcFile);
		
	}
}
