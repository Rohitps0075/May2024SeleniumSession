package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class sendkeyswithPause {

	static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		 driver = new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/search?q=");
		
		WebElement login=driver.findElement(By.xpath("//input[@name='userid']"));

		Actions act=new Actions(driver);
		
		String name="Rohit Shepur";
		
	
		char ch[]=name.toCharArray();
		
		for(char c:ch)
		{
			//Actions act=new Actions(driver);
			act.sendKeys(login, String.valueOf(c)).pause(200).perform();
			
		}
		
		doSendkeysWithPause(By.xpath("//input[@name='userid']"), " Shepur Rohit", 200);
	}

	public static void doSendkeysWithPause(By Locators,String text, long timeduration)
	
	{
		Actions act=new Actions(driver);
		char ch[]=text.toCharArray();
		for(char c:ch)
		{
			act.sendKeys(driver.findElement(Locators), String.valueOf(c)).pause(timeduration).perform();
		}
	}
}
