Feature: To sign up of new user account

Scenario Outline: Signup for new user account
Given launch the application
And user is navigationg to signup page
When enter first name as "<FirstName>" and last name as "<LastName>"
And enter address as "<Address>", city as "<City>", state as "<State>" and zip code as "<ZipCode>"
And enter phone number as "<PhoneNumber>"
And enter SSN as "<SSN>"
And enter username as "<UserName>", password as "<Password>" and confirm password as "<ConfirmPassword>"
And click on register button
Then validate successful registration message
And logout the application
And close the application

Examples:
|FirstName|LastName|Address|City|State|ZipCode|PhoneNumber|SSN|UserName|Password|ConfirmPassword|
|Samruddhi|Jagtap|ABC|Pune|Maharashtra|787888|78897897|780|sam123450|145656|145656|
|Rohit|Bhoite|XYZ|Satara|Maharashtra|898089|86669879|890|roh1230|2345|2345|
