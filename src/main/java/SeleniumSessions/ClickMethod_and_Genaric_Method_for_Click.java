package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickMethod_and_Genaric_Method_for_Click {
	
	static WebDriver driver;
	
	public static void main(String[] args) {
		 driver=new ChromeDriver();
		
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
//		driver.findElement(By.linkText("Login")).click();
//		driver.findElement(By.linkText("Register")).click();
	
		// the above two are not a good paractice so create generic methods.
		
		
		By Loginlink=By.linkText("Login");
		By Registerlink=By.linkText("Register");
		
		doClick(Loginlink);
		
		System.out.println("Login page clicked");
		
		driver.quit();
	}
	
	
	public static void doClick(By Locators)
	{
		getElement(Locators).click();
	}
	
	
	
	public static WebElement getElement(By Locators)
	{
		//make static webdriver as a global variable. so it can be access any where in the class
		
		return driver.findElement(Locators);
	}

	// now we can add the doclick method to element util, 
	
	
}
