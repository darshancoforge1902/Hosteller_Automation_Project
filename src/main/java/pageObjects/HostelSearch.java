package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HostelSearch {
	WebDriver driver;
	By selectHostel = By.xpath("//input[@id='react-select-:Rb6am:-input']");
	By checkInDate = By.xpath("//input[@id='checkInInput']");
	By checkOutDate = By.xpath("//input[@id='checkOutInput']");
	By bookNow  = By.xpath("//button[text()='Book now']");
	By addRoom = By.xpath("//button[text()='Add room']");
	By roomPrices = By.xpath("//span[@class='font-mulish font-extrabold']");
	
	
	public WebDriver getDriver() {
		return driver;
	}


	public List<WebElement> getAddRoom() {
		return driver.findElements(addRoom);
	}


	public WebElement getDate(String date) {
	
	return driver.findElement(By.xpath("//span[@class='rdrDayNumber']//span[ text()= '"+date+"']"));
	}


	public HostelSearch(WebDriver driver) {
		this.driver = driver;
	}


	public WebElement getSelectHostel() {
		return driver.findElement(selectHostel);
	}


	public WebElement getCheckInDate() {
		return driver.findElement(checkInDate);
	}


	public WebElement getCheckOutDate() {
		return driver.findElement(checkOutDate);
	}


	public WebElement getBookNow() {
		return driver.findElement(bookNow);
	}	
	public List<WebElement> getRoomPrices()
    {
        return driver.findElements(roomPrices);
    }
	
}
