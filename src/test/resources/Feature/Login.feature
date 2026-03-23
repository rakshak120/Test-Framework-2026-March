Feature: Login

Scenario: Successful login
Given user is on login page
When user enters username and password
Then login should be successful