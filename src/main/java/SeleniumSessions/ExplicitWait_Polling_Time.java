package SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait_Polling_Time {
	
	static WebDriver driver;
	
	public static void main(String[] args) {

		 driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By email=By.id("input-email22");
//		
//		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
//		
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10), Duration.ofSeconds(2));// interval time is 2sec means for every 2 sec the request will be sent.
//		
//		WebElement emailText= wait.until(ExpectedConditions.visibilityOfElementLocated(email));
//	
//		emailText.sendKeys("Rohitps@gmail.com");
//	
//	
//		/*
//		 * here i am intentionally passing the wrong locator, so webdriver wait will wait until 10 sec then it will throw the no such element
//		 * exception and also it will specifiy that we have waited for 10sec with 500 mill seconds interval
//		 * 
//		 * this 500 mill second is the default polling time or interval ot sleep time in selenium
//		 *
//		 * Polling time means once we run the script the request will go to server from server to the browser, if the element is not found then the request will be sent after after every
//		 * 500 mill seconds untill the give time duration is completed 
//		 * here we have give time as 10sec so for 500mill seconds the request will be sent until the 10sec is completed.
//		 * 
//		 *  
//		 *  we can provide our own interval time, webdriverwait constructor is overloaded constructor (uncomment line no-24_
//		 */

		getElementVisible(10, 2, email);
	}
	
	// genaric methods with interval time
	
	public static WebElement getElementVisible(int timeout, int intervalTime, By Locators)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10), Duration.ofSeconds(2));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(Locators));
	}
	
	

}
