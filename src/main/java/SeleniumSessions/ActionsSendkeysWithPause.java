package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsSendkeysWithPause {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		By FN=By.id("input-firstname");
		
//		String name="Rohit Shepur";
//		
//		Actions act=new Actions(driver);
//		char ch[]=name.toCharArray();
//		
//		for(char c: ch) {
//			
//			act.sendKeys(driver.findElement(FN), String.valueOf(c)).pause(200).perform();
//			
//		}
		
		// using generic method
		doActionsSendKeysWithPause("Shepur Rohit Nirmala", FN, 300);
		
	}
	
	
	public static void doActionsSendKeysWithPause(String value, By Locators ,long TimePeriod)
	{
		Actions act=new Actions(driver);
		
	char ch[]=value.toCharArray();
		
	for(char c:ch)
	{
		act.sendKeys(getElement(Locators), String.valueOf(c)).pause(TimePeriod).perform();
	}
		
	}
	public static WebElement getElement(By Locators)
	{
		return driver.findElement(Locators);
	}
}
