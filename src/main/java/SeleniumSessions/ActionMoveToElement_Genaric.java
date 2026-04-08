package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionMoveToElement_Genaric {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver= new ChromeDriver();
		
		driver.get("https://www.spicejet.com/");
		
		//parentChildMenu("Add-ons", "Zero Cancellation");
		
		// or we can use below method here we need to pass the locators
		
		By addOns=By.xpath("//*[text()='Add-ons']");
		By Zero_Cancellation=By.xpath("//div[text()='Zero Cancellation']");
		 parentChildMenu(addOns, Zero_Cancellation);
		
		driver.quit();
		
	}
	
	// add below methods to element util
	
	public static void parentChildMenu(By parentMenu, By childMenu) throws InterruptedException
	{
		Actions act=new Actions(driver);
		
		act.moveToElement(getElement(parentMenu)).perform();
		
		Thread.sleep(4000);
		
		getElement(childMenu).click();
	}
	
	
	public static void parentChildMenu(String parentMenu, String childMenu) throws InterruptedException
	{
		Actions act=new Actions(driver);
		
		act.moveToElement(getElement(By.xpath("//*[text()='"+parentMenu+"']"))).perform();
		
		Thread.sleep(4000);
		
		getElement(By.xpath("//*[text()='"+childMenu+"']")).click();
		
	}
	
	
	
	public static WebElement getElement(By Locators)
	{
		return driver.findElement(Locators);
	}
	
	
	
}
