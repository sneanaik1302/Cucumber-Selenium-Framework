Feature: to test login functionality

Scenario: to login to homepage using valid credentials
Given user is on login page
When user enters valid username and password
And user clicks on Submit button
Then user is logged in successfully



