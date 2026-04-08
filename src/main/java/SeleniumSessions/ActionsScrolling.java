package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsScrolling {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {

		driver=new ChromeDriver();
		
		driver.get("https://selectorshub.com/xpath-practice-page/");
		
		Actions act=new Actions(driver);
		
		// here scroll we done for 3 times, if use one sendkeys then only one scroll will be happened
//		act.sendKeys(Keys.PAGE_DOWN).sendKeys(Keys.PAGE_DOWN).sendKeys(Keys.PAGE_DOWN).perform();
//		
//		Thread.sleep(3000);
//		
//		act.sendKeys(Keys.PAGE_UP).sendKeys(Keys.PAGE_UP).sendKeys(Keys.PAGE_UP).perform();
		

		// Scroll to bottom of the page.
		
		act.sendKeys(Keys.END).perform();
		
		Thread.sleep(3000);
		
		//scroll to top of the page
		
		act.sendKeys(Keys.HOME).perform();
		
		Thread.sleep(3000);
		
		// scroll to specife element
		
		act.scrollToElement(driver.findElement(By.xpath("//button[text()='Open Modal']"))).perform();
		
		
		
		
		
		
	}

}
