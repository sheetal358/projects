# Author: SHEETAL
# Keywords Summary: LOGIN FUNCTIONALITY
Feature: To check the login functionality

  Background: For the scenarios in the feature file, the user is expected to be on the login page
    Given open the browser and enter the URL

   Scenario: Users log in with invalid credentials
    When the user enters valid username and invalid password
    And the user clicks the login button
    Then the user should not be logged in
    And error message should be displayed on screen
    And the browser is closed
    
    Scenario: Users log in with invalid credentials
    When the user enters invalid username and valid password
    And the user clicks the login button
    Then the user should not be logged in
    And error message should be displayed on screen
    And the browser is closed
	    
    Scenario: Users log in with valid credentials
    When the user enters valid credentials
    And the user clicks the login button
    Then the user should be logged in successfully
    And the browser is closed
    
     Scenario: Users log in with invalid credentials
    When the user enters invalid username and invalid password
    And the user clicks the login button
    Then the user should not be logged in
    And error message should be displayed on screen
    And the browser is closed
    
    Scenario: Users log in with invalid credentials
    When the user enters empty credentials
    And the user clicks the login button
    Then the user should not be logged in
    And error message should be displayed on screen
    And the browser is closed

    Scenario: Login with no network
    When the user simulates a no network
    And the user enters valid credentials
    And the user clicks the login button
    Then the user should see an appropriate loading or timeout message
    
    Scenario: Request Password Reset with Valid Email
    When the user clicks on the forgot password link
    And clicks the Send Login Link button
    Then the user should receive a password reset link on phone
    And it should contain a reset link

