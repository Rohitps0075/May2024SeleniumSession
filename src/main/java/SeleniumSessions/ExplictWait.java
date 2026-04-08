package SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplictWait {
/*
 * there is a interface Wait(I) which has until(abstract method)-->this is implemented by fluentwait(this is class C)and has until method and 
 * other indiusial methods.---> the flunet class is extend by WebDriver wait class and this does not have any method
 * 
 * so basically there are only 2 types of wait static and dynamic
 * 
 * in dynamic we have explict wait this wait contains fluent wait and webdriver wait.
 * 
 */
	static WebDriver driver;
	public static void main(String[] args) {

		 driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		By email=By.id("input-email");
		
		WebElement ele=wait.until(ExpectedConditions.presenceOfElementLocated(email));
		//the return type of expected conditions methods may vary.
		ele.sendKeys("Rohit@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("qwerty");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		
		
		
	}

	// generic method
	// add to element util
	public static WebElement waitForElementPresence(By Locators, int timeouts)
	{
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		return wait.until(ExpectedConditions.presenceOfElementLocated(Locators));
	}
	
	/*
	 * what is meant by presence of element located
	 * ans: this method will wait the element is presence in the DOm , 
	 * this method will not bother about the element is present or visable on the page.
	 * 
	 * so instead of using this method we use visiablity of element located
	 * this method will check the element is present in the DOM as will as on the page
	 * and visiblity means the element height and width should be greaterthan 0px 
	 * 
	 * this is an interview question what is the diffrence between pressence of element located and visiblity of element located.
	 * 
	 */
	
	public static WebElement  waitforVisiablityofElementLocated(By Locators, int timeouts)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(Locators));
		
	}
	//do click
	public static void doClick(By Locators, int timeouts)
	{
		waitForElementPresence(Locators, timeouts).click();
	}
	
	public static void doSendkeys(By Locators, int timeouts, String value)
	{
		waitforVisiablityofElementLocated(Locators, timeouts).sendKeys(value);
	}
	
	
	/*
	 * what happens when we use both implicitly wait and explicitly wait
	 * Ans:- when we use both at a time, unnessarly more wait time will be allplied,
	 * chance are there the implicit wait can't able to find the element but explict wait able to find so never use both the waits at a
	 * time
	 * 
	 */
}




























