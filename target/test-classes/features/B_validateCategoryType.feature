@filterByPrice
Feature: Searching for hostel 

Scenario Outline: Validating Hostel search
	Given user is home page
	When clicks login 
    And user enters email "darshanjain1905@gmail.com" and password "darshan@12345"
	Then user is successfully logged in 
	Given user is Hostel Search screen
	When user select hostel <hostel> checkin <checkin> and checkout <checkout>
	Then Search is validated
	
Examples:
| hostel | checkin | checkout |
| "Delhi"| "25"    | "27"     |