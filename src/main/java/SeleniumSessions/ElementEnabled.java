package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementEnabled {

	static WebDriver driver;
	
	public static void main(String[] args) {

		//WebDriver
		driver=new ChromeDriver();
		
		driver.get("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
		
		
		boolean b=driver.findElement(By.id("pass")).isEnabled();
		
		System.out.println(b);// o/p false
		
		//driver.quit();
		
		
		// similar to is displayed method we will create the generic method to handle execution when we send the worng locator.
		
		//see below the use of generic method
		
		By password=By.id("pass11");// here i am passing the wrong locator to check the generic method
		
		boolean b2=isElementEnabled(password);
		System.out.println(b2);
		
	}
	
	
	// add this to element util
	
	public static boolean isElementEnabled(By Locators)
	{
		try {
			return getElement(Locators).isEnabled();
		} catch (NoSuchElementException e) {
			
			System.out.println("please pass the with locator "+Locators);
			return false;
			
		}
	}
	
	
	public static WebElement getElement(By Locator)
	{
		return driver.findElement(Locator);
	}

}
