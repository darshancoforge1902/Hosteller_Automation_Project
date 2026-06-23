package stepDefinations;

import java.util.ArrayList;
import java.util.List;
//import java.util.logging.LogManager;
import java.util.*;

import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import base.Base;
import io.cucumber.core.logging.Logger;
//import io.cucumber.core.logging.Logger;
import io.cucumber.java.en.*;
import pageObjects.LoginPage;
import pageObjects.HostelSearch;

//import org.rythmengine.logger.Logger;

public class B_SearchingForHostel extends Base {
//	private static final Logger logger = LogManager.getLogger(A_LoginStep.class);
	LoginPage loginPage;
	HostelSearch hostelSearch;
	WebElement filterByPrice;
	String inputRange;
	List<WebElement>flowerList = new ArrayList<>();
		
	@Given("user is Hostel Search screen")
	public void user_is_on_search_screen_and_in_stock_is_checked() {
		try {
			hostelSearch = new HostelSearch(getDriver());
					
		}
		catch(Exception ex)
		{
		}
	}
	@When("user select hostel {string} checkin {string} and checkout {string}")
	public void user_select_hostel_hostel_checkin_checkin_and_checkout_checkout(String hostel, String checkIn, String checkOut) {
		try
		{
			Actions action = new Actions(getDriver());
			
			Thread.sleep(3000);
			hostelSearch.getSelectHostel().sendKeys(hostel);
			Thread.sleep(3000);
			action.sendKeys(Keys.ENTER).perform();
			hostelSearch.getCheckInDate().click();
			Thread.sleep(3000);
			hostelSearch.getDate(checkIn).click();
			Thread.sleep(3000);
			hostelSearch.getDate(checkOut).click();
			Thread.sleep(3000);
			hostelSearch.getBookNow().click();
			Thread.sleep(3000);
			
		}
		catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		}
	}
	@Then("Search is validated")
	public void price_is_validated() {
		try {
			Thread.sleep(5000);
			List<WebElement> roomPrices =hostelSearch.getRoomPrices();
			System.out.println(roomPrices);
	

			Assert.assertTrue(roomPrices.size() > 0);

			for(WebElement roomPrice : roomPrices)
			{				
			    String amount = roomPrice.getText();
				if(amount.isEmpty())
					continue;
			    System.out.println(amount);
			    Assert.assertTrue(Integer.parseInt(amount) > 0);			
			}
		}catch (Exception ex)
		{
			System.out.println(ex.getMessage());
			
		}
}
}