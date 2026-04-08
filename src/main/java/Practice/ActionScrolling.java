package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionScrolling {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		Actions act=new Actions(driver);
		
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		Thread.sleep(3000);
		
		act.sendKeys(Keys.PAGE_DOWN).perform();
	
		Thread.sleep(3000);
		
		act.sendKeys(Keys.PAGE_UP).perform();
		
		Thread.sleep(3000);
		act.sendKeys(Keys.PAGE_UP).perform();
		
		
		Thread.sleep(3000);
		act.sendKeys(Keys.END).perform();
		
		Thread.sleep(3000);
		act.sendKeys(Keys.HOME).perform();
		
		Thread.sleep(3000);
		act.scrollToElement(driver.findElement(By.xpath("//h2[text()='Visitors']"))).perform();
		
		
	}
	

}
