package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
	WebDriver driver;
	By signInBtn = By.xpath("//button[@type='submit']");
	By email = By.xpath("//input[@class='bg-white font-mulish border border-gray-300 rounded-sm p-2 w-full']");
	By password = By.xpath("//input[@class='bg-white font-mulish border border-gray-300  rounded-sm p-2 w-full']");	
	
	public LoginPage(WebDriver driver) {
		
		this.driver = driver;
	}
	
	public WebElement getSignInBtn() {
		return driver.findElement(this.signInBtn);
	}
	
	public WebElement getEmail() {
		return driver.findElement(this.email);
	}
	
	public WebElement getPassword() {
		return driver.findElement(this.password);
	}

}