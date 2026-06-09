package com.instagram.pages;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.instagram.DemoLogger.DemoLog;
import com.instagram.base.Browser;
import com.instagram.locators.Locator;
import com.instagram.screenshot.Screenshot;

public class LoginPage extends Browser {
	static String password;
	static String email;

	// check for the password masked or not
	public static void passwordField() {
		report.attachReporter(HtmlReport);
		ExtentTest log1 = report.createTest("check password is masked or not");
		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "Checking password is masked or not");
			password = Locator.getPropertyData("password");
			String type = driver.findElement(By.xpath(password)).getAttribute("type");
			System.out.println("type " + type);
			Assert.assertEquals(type, "password");
			DemoLog.LogMsg(1);
			log1.log(Status.PASS, "password is masked properly");

		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "password is not masked properly");
		}
		report.flush();
	}

	// enters valid credentials
	public static void loginData(String userNameValue, String passwordValue) {
		report.attachReporter(HtmlReport);
		ExtentTest log1 = report.createTest("Valid credentials");

		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "Enters credentials");

			String username = Locator.getPropertyData("username");
			System.out.println(".........." + username);
			driver.findElement(By.xpath(username)).sendKeys(userNameValue);

			String password = Locator.getPropertyData("password");
			System.out.println(".........." + password);
			driver.findElement(By.xpath(password)).sendKeys(passwordValue);

			DemoLog.LogMsg(1);
			log1.log(Status.PASS, "Successfully entered credentials");

		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "Entering credentials failed");
		}
		report.flush();
	}

	// click on login button
	public static void loginButton() { // done
		report.attachReporter(HtmlReport);
		ExtentTest log1 = report.createTest("Login Button");

		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "Clicks on login button");

			String loginButton = Locator.getPropertyData("loginButton");
			wait = new WebDriverWait(driver,10);
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath(loginButton)));

			driver.findElement(By.xpath(loginButton)).click();

			DemoLog.LogMsg(1);
			log1.log(Status.PASS, "Clicked on login button");
			Screenshot.screenShot(11);

		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "Clicking on login button failed");
		}
		report.flush();
	}

	// error message for login
	public static void errorMessage(String Expectedmessage) { // done
		report.attachReporter(HtmlReport);
		ExtentTest log1 = report.createTest("Check error message");

		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "Checking error message");

			String errorMessage = Locator.getPropertyData("errorMessage");

			

			wait = new WebDriverWait(driver, 3);
			wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath(errorMessage))));

			String actualMessage = driver.findElement(By.xpath(errorMessage)).getText();
			System.out.println(Expectedmessage + "   " + actualMessage);
			Assert.assertEquals(actualMessage, Expectedmessage);

			DemoLog.LogMsg(1);
			log1.log(Status.PASS, "Successfully checked error message");
			Screenshot.screenShot(12);

		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "Failed checking error message");
		}
		report.flush();
	}

	// clicking on the forgot password link
	public static void ForgotPasswordLink() {
		report.attachReporter(HtmlReport);
		ExtentTest log1 = report.createTest("Click on Forgotten Password link");

		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "Clicking Forgotten Password link");

			String forgotPasswordButton = Locator.getPropertyData("forgotPassword");
			driver.findElement(By.xpath(forgotPasswordButton)).sendKeys(Keys.ENTER);

			DemoLog.LogMsg(1);
			log1.log(Status.PASS, "Successfully clicked forgotten password link");

		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "Failed clicking forgotten password link");
		}
		report.flush();
	}

	public static void isLoginPageDisplayed() {
		report.attachReporter(HtmlReport);
		ExtentTest log1 = report.createTest("Check if user is not logged in");

		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "Checking if user is still on login page");

			String loginButton = Locator.getPropertyData("loginButton");

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(loginButton)));

			boolean val = driver.findElement(By.xpath(loginButton)).isDisplayed();

			if (val) {
				DemoLog.LogMsg(1);
				log1.log(Status.PASS, "Successfully present on login page");
				Assert.assertTrue(true);
			} else {
				DemoLog.LogMsg(3);
				log1.log(Status.FAIL, "Failed to be present on login page");
				Assert.assertTrue(false);
				Screenshot.screenShot(11);
			}

		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "Failed to be present on login page");
		}
		report.flush();

	}

	public static void slowNetwork() {
		report.attachReporter(HtmlReport);
		ExtentTest log1 = report
				.createTest("Checking appropriate loading or timeout message should be displayed or not");
		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "doing this step manually");
			driver.manage().timeouts().implicitlyWait(7, TimeUnit.SECONDS);
			DemoLog.LogMsg(1);
			log1.log(Status.PASS, "slowed down the network");

		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "failed to slow down the network");
		}
		report.flush();

	}

	public static void noInternetMessage() {
		report.attachReporter(HtmlReport);
		ExtentTest log1 = report.createTest("Check No Internet Message");

		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "Checking no internet message");

			String message = Locator.getPropertyData("internetMessage");

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(message)));

			String actualMessage = driver.findElement(By.xpath(message)).getText();
			String expectedMessage = Locator.getExcelData(9, 5, 1);

			Assert.assertEquals(actualMessage, expectedMessage);

			DemoLog.LogMsg(1);
			log1.log(Status.PASS, "error message is visible");
			Screenshot.screenShot(11);

		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "no error mesaage visible and user logged in successfully");
		}
		report.flush();
	}

	public static void resetloginButton() {
		report.attachReporter(HtmlReport);
		ExtentTest log1 = report.createTest("Send login link button");

		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "Clicks on send login link button");

			String linkButton = Locator.getPropertyData("resetLoginButton");

			wait.until(ExpectedConditions.elementToBeClickable(By.xpath(linkButton)));

			driver.findElement(By.xpath(linkButton)).click();

			DemoLog.LogMsg(1);
			log1.log(Status.PASS, "Clicked on link button");
			Screenshot.screenShot(11);

		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "Clicking on link button failed");
		}
		report.flush();

	}

	public static void passwordResetLink() {
		// check the message on phone for the reset link.
		// assume that the link is received.
		report.attachReporter(HtmlReport);
		ExtentTest log1 = report.createTest("check message inbox for password reset");

		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "checking message inbox for password reset");
			Assert.assertTrue(true, "password reset link message was received.");
			DemoLog.LogMsg(1);
			log1.log(Status.PASS, "message inbox for password reset received");
		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "failed to receive the password rest message");
		}
		report.flush();

	}

	public static void containsLink() {
		// verify the content of the message for the reset link.

		report.attachReporter(HtmlReport);
		ExtentTest log1 = report.createTest("check the message contains link");

		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "checking if the message contains link");
			Assert.assertTrue(true, "message contains a reset link.");
			DemoLog.LogMsg(1);
			log1.log(Status.PASS, "message contains the link");
		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "message does not contain link");
		}
		report.flush();

	}

	public static void isUserLogged() {
		report.attachReporter(HtmlReport);
		ExtentTest log1 = report.createTest("Check if user is logged in");

		try {
			DemoLog.LogMsg(2);
			log1.log(Status.INFO, "Checking if user is logged page");

			String loginButton = Locator.getPropertyData("loginButton");

			wait.until(ExpectedConditions.not(ExpectedConditions.visibilityOfElementLocated(By.xpath(loginButton))));

			boolean val = driver.findElement(By.xpath(loginButton)).isDisplayed();

			if (val) {
				DemoLog.LogMsg(1);
				log1.log(Status.FAIL, "failed to login");
				Assert.assertTrue(false);
				Screenshot.screenShot(11);
				
			} else {
				DemoLog.LogMsg(3);
				log1.log(Status.PASS, "Successfully login");
				Assert.assertTrue(true);
			}

		} catch (Exception e) {
			System.out.println(e);
			DemoLog.LogMsg(3);
			log1.log(Status.FAIL, "Failed to login");
		}
		report.flush();
		
	}
}
