package Practice;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GetTitleWithWaits {
	static WebDriver driver;
	public static void main(String[] args) {


		 driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	
//		boolean flag=waitforTitle(10,"Register Account");
//		
//		if(flag)
//		{
//			System.out.println(driver.getTitle());
//		}
//		else
//		{
//			System.out.println("title is not present.");
//		}
//	
		
		String title=waitforTitleandReturn(10, "Register Acc");
		System.out.println(title);
	}

	public static boolean waitforTitle(int timeouts, String expectedTitle)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		
		try
		{
		return wait.until(ExpectedConditions.titleIs(expectedTitle));
		}
		catch(TimeoutException e)
		{
			System.out.println("title does not match");
			return false;
		}	
	}
	
	
	
	public static String waitforTitleandReturn(int timeouts, String expectedTitle)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(timeouts));
		
		try
		{
			wait.until(ExpectedConditions.titleIs(expectedTitle));
			return driver.getTitle();
		}
		catch(TimeoutException e)
		{
			System.out.println("Title is not present");
			return "============== -1 title is not presenet =======================";
		}
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
