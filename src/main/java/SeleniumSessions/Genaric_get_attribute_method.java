package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Genaric_get_attribute_method {
	static WebDriver driver;
	
	public static void main(String[] args) {
		
		 driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		By firstName=By.id("input-firstname");
		By lastName=By.id("input-lastname");
		
		
		dosendkeys(firstName, "Rohit Shepur");
		dosendkeys(lastName, "Shepur Rohit");
		
		String Placholder_of_firstname=doElementgetAttribute(firstName, "placeholder");
		System.out.println(Placholder_of_firstname);
		
		
		String entered_Value=doElementgetAttribute(lastName, "value");
		System.out.println(entered_Value);
			
		driver.quit();
	}
	
	// add this to element util.
	public static String doElementgetAttribute(By Locators, String attrvalue)
	{
		return getElement(Locators).getAttribute(attrvalue);
	}
	
	
	public static void dosendkeys(By Locator, String value)
	{
		getElement(Locator).sendKeys(value);
	}
	
	
	public static WebElement getElement(By Locators)
	{
		return driver.findElement(Locators);
	}
}
