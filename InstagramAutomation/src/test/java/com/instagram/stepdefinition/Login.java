package com.instagram.stepdefinition;

import java.io.IOException;

import com.instagram.base.Browser;
import com.instagram.locators.Locator;
import com.instagram.pages.LoginPage;

import io.cucumber.java.en.*;

public class Login {
	
	@Given("open the browser and enter the URL")
	public void open_the_browser_and_enter_the_URL() {
		Browser.setDriver();
		Browser.getUrl(Locator.getPropertyData("url"));
	}

	@When("the user enters valid username and invalid password")
	public void the_user_enters_valid_username_and_invalid_password() throws IOException {
			String username =Locator.getExcelData(3, 2, 0);
			String password =Locator.getExcelData(3, 3, 0);
			LoginPage.loginData(username,password);
	}
	@When("the user enters invalid username and valid password")
	public void the_user_enters_invalid_username_and_valid_password() throws IOException {
			String username =Locator.getExcelData(4, 2, 0);
			String password =Locator.getExcelData(4, 3, 0);
			LoginPage.loginData(username,password);
	}
	@When("the user enters invalid username and invalid password")
	public void the_user_enters_invalid_username_and_invalid_password() throws IOException {
			String username =Locator.getExcelData(5, 2, 0);
			String password =Locator.getExcelData(5, 3, 0);
			LoginPage.loginData(username,password);
	}
	@When("the user enters empty credentials")
	public void the_user_enters_empty_credentials() throws IOException {
			String username =Locator.getExcelData(6, 2, 0);
			String password =Locator.getExcelData(6, 3, 0);
			LoginPage.loginData(username,password);
	}
	
	@When("the user enters valid credentials")
	public void the_user_enters_valid_credentials() throws IOException {
		String username = Locator.getExcelData(1,2,0);
		String password = Locator.getExcelData(1,3,0);
		LoginPage.loginData(username, password);
	}

	@When("the user clicks the login button")
	public void the_user_clicks_the_login_button() {
		LoginPage.loginButton();
	}
	
	@Then("the user should be logged in successfully")
	public void the_user_should_be_logged_in_successfully() {
	    LoginPage.isUserLogged();
	}

	@Then("the user should not be logged in")
	public void the_user_should_not_be_logged_in() {
		LoginPage.isLoginPageDisplayed();
	}

	@Then("error message should be displayed on screen")
	public void error_message_should_be_displayed_on_screen() throws IOException {
		String data = Locator.getExcelData(3, 4, 0);
		LoginPage.errorMessage(data);  //create excel and pass the i,j,k value
	}

	@Then("the browser is closed")
	public void the_browser_is_closed() {
		Browser.closeBrowser();
	}

	@When("the user simulates a no network")
	public void the_user_simulates_a_no_network() {
	    LoginPage.slowNetwork();
	}

	@Then("the user should see an appropriate loading or timeout message")
	public void the_user_should_see_an_appropriate_loading_or_timeout_message() {
	    LoginPage.noInternetMessage();
	}
	
	@When("the user clicks on the forgot password link")
	public void the_user_clicks_on_the_forgot_password_link() {
	    // Write code here that turns the phrase above into concrete actions
		LoginPage.ForgotPasswordLink();
	}


	@When("clicks the Send Login Link button")
	public void clicks_the_Send_Login_Link_button() {
	    LoginPage.resetloginButton();
	}

	@Then("the user should receive a password reset link on phone")
	public void the_user_should_receive_a_password_reset_link_on_phone() {
	    LoginPage.passwordResetLink();
	}

	@Then("it should contain a reset link")
	public void it_should_contain_a_reset_link() {
		LoginPage.containsLink();
	}

}
