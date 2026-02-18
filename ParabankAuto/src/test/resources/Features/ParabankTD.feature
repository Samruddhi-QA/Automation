Feature: To test the customer login for Parabank application

Background: 
Given launch the application

Scenario: Login using invalid credentials

When enter the username as "sample1234" and password as "sample1234"
And click on login button
Then validate error message
And close the application