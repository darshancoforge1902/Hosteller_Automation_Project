@login
#Feature: This is to validate login functionality
#Scenario: Positive test case
#	Given user is on screen
	
Feature: Login functionality of registered user
	
	Scenario: login via email and password
	Given user is home page
	When clicks login 
	And user enters email "darshanjain1905@gmail.com" and password "darshan@12345"
	Then user is successfully logged in 
