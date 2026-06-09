Feature: annotation 
#This is how background can be used to eliminate duplicate steps 

Background: User navigates to Facebook 
   Given I am on Facebook login page 

#Scenario with AND 
Scenario: 
   When I enter username as "TOM"
   And I enter password as "JERRY" 
   Then Login should fail 

#Scenario with BUT 
Scenario: 
   When I enter username as "TOM" 
   And I enter password as "JERRY" 
   Then Login should fail 
   But Relogin option should be available
   
Scenario Outline − Login functionality for a social networking site.
Given user navigates to Facebook
When I enter Username as "<username>" and Password as "<password>"
Then login should be unsuccessful

Examples:
| username  | password  | 
| username1 | password1 | 
| username2 | password2 |