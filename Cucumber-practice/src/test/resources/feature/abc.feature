Feature: Login functionality

Background: User is on login page
Given User is on login page

Scenario Outline: User provide correct credentials
When I enter the "<username>"
and the "<password>"
and I click on login button
then a confirmation message should be visible

Examples:
|username |password|
|abc      |asd| 