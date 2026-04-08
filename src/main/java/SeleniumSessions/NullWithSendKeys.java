package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NullWithSendKeys {

	
	static WebDriver driver;
	public static void main(String[] args) {

		//WebDriver 
		driver=new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//driver.findElement(By.id("input-email")).sendKeys(null);// will throw an illegal argument exception we can sent null to sendkeys.
		
		//driver.findElement(By.id("input-email")).sendKeys("");// same for this we can't send blank string
		
		/*
		 * when we use sendkeys, the sendkeys will accept both string as well as a charsequence
		 * 
		 * charsequence is an interface avilable in java
		 * see the example below 
		 */
		
		
		
		
		String s="rohit";
		StringBuffer s1=new StringBuffer("P");
		StringBuilder s2=new StringBuilder("Shepur");
		
		
		
		driver.findElement(By.id("input-email")).sendKeys(s,s1,s2);// in the text box it will enter all the value in the text field
		
		By Password=By.xpath("//*[@id=\"search\"]/input");
		
		String s3="Nimi";
		String s4="Vadhi";
		String s5="nagaraju";
		
		dosendkeys(Password, s3,s4,s5);
		
		
		
		
		
}

	// so we can create a generic method for sendkeys in the element util.
	// already we have a generic method this is a overloaded method.
	
	// moving the below method to element util 
	public static void dosendkeys(By Locators, CharSequence... value)// ... (3dots)is a mandatory when creating the generic method. 
	{
		getElement(Locators).sendKeys(value);
	}
	public static WebElement getElement(By Locators)
	{
		return driver.findElement(Locators);     // make webdriver as static so it can be accessed through out the class
	}
	
	
	
	
}
