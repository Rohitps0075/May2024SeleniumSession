package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionMoveToElement {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		
		driver=new ChromeDriver();
		
		driver.get("https://www.spicejet.com/");
		
		Thread.sleep(4000);
		
		Actions act=new Actions(driver);
		
		act.moveToElement(driver.findElement(By.xpath("//*[text()='Add-ons']"))).perform();
		//perform method will help to perform the action on the element , without perform action will not be completed.
		Thread.sleep(4000);
		driver.findElement(By.xpath("//div[text()='SpiceLock']")).click();
		
		
		
	}
}
