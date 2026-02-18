Feature: To signup for new customer account

Background:
Given launch the application

Scenario: Signup for new account
Given user is navigationg to signup page
When user entered signup details
|Samruddhi|Jagtap|ABC|Pune|Maharashtra|44444|576768|898|sam12367|sam123|sam123|
Then click on register button
And validate successful registration message
And logout the application
And close the application