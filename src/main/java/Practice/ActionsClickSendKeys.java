package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClickSendKeys {
static WebDriver driver;
	public static void main(String[] args) {
		 driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/search?q=");
		
		Actions act=new Actions(driver);
		
		//act.click(driver.findElement(By.xpath("//input[@class='gsc-input']"))).perform();
		
		// click()---> will click where ever the cursor is presenet
		//click(webElement) will move that particular webelement and will doclick();
		
		act.sendKeys(driver.findElement(By.xpath("//input[@class='gsc-input']")), "rohit").perform();
		
		// sendkeys(charsequence...char)-- will enter the value wherever the cursor is preasent
		// sendkeys(webElement ele, charsequesnce...char)-- wil  move to the particular element and do the sendkeys.
		
		
		
	}
	
	
	public static void doActionSendkeys(By Locators, String value)
	{
		Actions act=new Actions(driver);
		act.sendKeys(driver.findElement(Locators), value).perform();
	}

	public static void doActionsClick(By Locators)
	{
		Actions act=new Actions(driver);
		act.click(driver.findElement(Locators)).perform();
	}
}
