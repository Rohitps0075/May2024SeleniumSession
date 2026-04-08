package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByLocators_concept {
	static WebDriver driver;

	public static void main(String[] args) {


		 driver=new ChromeDriver();
		
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//1 approach
		
//		driver.findElement(By.id("input-email")).sendKeys("Rohitps");
//		driver.findElement(By.id("input-password")).sendKeys("Qwerty");
		
		
		// 2nd approach
		
//		WebElement ele1=driver.findElement(By.id("input-email"));
//		WebElement ele2=driver.findElement(By.id("input-password"));
//		
//		ele1.sendKeys("rohit");
//		ele2.sendKeys("qwerty");
		
		//3rd approach.
		
//		By emailid=By.id("input-email");
//		By password=By.id("input-password");
//		
//		
//		WebElement element1=driver.findElement(emailid);
//		WebElement element2=driver.findElement(password);
//		
//		
//		element1.sendKeys("Rohitps");
//		element2.sendKeys("qwerty");
		
		//4th approach 
//		
//		By emailid=By.id("input-email");
//		By password=By.id("input-password");
//		
//		WebElement ele=getelement(emailid);
//		WebElement ele2=getelement(password);
//		
//		
//		ele.sendKeys("Rohitps");
//		ele2.sendKeys("Qwerty");
	
		
		//5th approach
//		By emailid=By.id("input-email");
//		By password=By.id("input-password");
//		
//		
//		dosendKeys(emailid, "rohitps123");
//		dosendKeys(password, "Qwertyui");
//		
		
		
		// 6th approach witl elementutil
		
		By emailid=By.id("input-email");
    	By password=By.id("input-password");
    	
    	
    	Elementutil elutil=new Elementutil(driver);
    	
    	elutil.dosendKeys(emailid, "rohitps4567");
    	elutil.dosendKeys(password, "Qwertyuihhj");
		
		
		
		
	}
	
	public static void dosendKeys(By Locators, String value)
	{
		 getelement(Locators).sendKeys(value);
	}
	
	
	
	
	public static WebElement getelement(By Locators)
	{
		return driver.findElement(Locators);
	}

}
