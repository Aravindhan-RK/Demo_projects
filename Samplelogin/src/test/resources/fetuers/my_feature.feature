Feature: User login
Scenario: Successful login with valid credentials
Given the user is on the login page
When the user enters "username" and "password"
And clicks the "Login" button
Then the user should be redirected to the dashboard
