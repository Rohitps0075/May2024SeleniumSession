package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Genaric_Method_checkElementPresent {

	static WebDriver driver;
	public static void main(String[] args) {

		driver=new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By firstname=By.id("input-email");
		
		By WrongLocator=By.id("Rohit");
		
		
		boolean flag=isElementPresent(firstname);
		System.out.println(flag);
		
		boolean flag1=isElementPresent(firstname, 1);
		System.out.println(flag1);
		
		boolean flag2=isElementnotPresent(WrongLocator);
		System.out.println(flag2);
		
		boolean flag3=isElementPresentMultipleTimes(firstname);
		System.out.println(flag3);
		
		driver.quit();
	}
	
	// adding the below method to element util
	public static List<WebElement> getElements(By Locators)
	{
		return driver.findElements(Locators);
	}
	public static int getElementSize(By Locators)
	{
		return getElements(Locators).size();
	}
	
	public static boolean isElementPresent(By Locators)
	{

		if(getElementSize(Locators)==1)
		{
			return true;
		}
		return false;
	
	}
	public static boolean isElementPresent(By Locators, int ExpectedElementcount)
	{
		if(getElementSize(Locators)==ExpectedElementcount)
		{
			return true;
		}
		return false;
	}

	public static boolean isElementnotPresent(By Locators)
	{
		if(getElementSize(Locators)==0)
		{
			return true;
		}
		return false;
	}
	
	public static boolean isElementPresentMultipleTimes(By Locators)
	{
		if(getElementSize(Locators)>=1)
		{
			return true;
		}
		return false;
	}
}
