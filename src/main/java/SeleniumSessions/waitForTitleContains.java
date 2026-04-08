package SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class waitForTitleContains {
	static WebDriver driver;
	public static void main(String[] args) {

		 driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Boolean flag=wait.until(ExpectedConditions.titleContains("Log"));

		System.out.println(flag);
		
		
		//using genaric method
		
		String title=getTitleContains("Account", 5);
		System.out.println(title);
		
		// for url
		
		String URL=getPageURL("opencart", 5);
		System.out.println(URL);
		
		System.out.println("*****************");
		
		// using simplifed version
		Elementutil elutil=new Elementutil(driver);
		String title1=elutil.waitForTitleAndReturn("Account Login", 5);
		System.out.println(title1);
		
		String title2=elutil.waitForTitleContainsAndReturn("Login", 5);
		System.out.println(title2);
		
		String url=elutil.waitforURLConatinsAndReturn("opencart", 5);
		System.out.println(url);
		
	}

	// generic method for get title
	public static boolean waitForTitleContains(String fractionTitle, int timeout)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeout));
		
		try
		{
			return wait.until(ExpectedConditions.titleContains(fractionTitle));
		}
		
		catch(TimeoutException e)
		{
			System.out.println("Title is not Matched");
			return false;
		}
	}
	public static String getTitleContains(String fractionTitle, int timeout)
	{
		if(waitForTitleContains(fractionTitle, timeout))
		{
			return driver.getTitle();
		}
		else
		{
			return "-1";
		}
	}
	
	// generic method for get URL
	
	public static Boolean waitforURLConatins(String fractionURL, int timeout)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeout));
		
		try
		{
			return wait.until(ExpectedConditions.urlContains(fractionURL));
		}
		catch(TimeoutException e)
		{
			System.out.println("URL is Not Matched");
			return false;
		}
		
	}
	
	public static String getPageURL(String fractionURL, int timeout) {
		
		if(waitforURLConatins(fractionURL, timeout))
		{
			return driver.getCurrentUrl();
		}
		else
		{
			return "-1";
		}
	}
	
	// simplified versrion of the above methods
	public static String waitForTitleContainsAndReturn(String fractionTitle, int timeout)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeout));
		
		try
		{
			 wait.until(ExpectedConditions.titleContains(fractionTitle));
			return driver.getTitle();
		}
		
		catch(TimeoutException e)
		{
			System.out.println("Title is not Matched");
			return "-1";
		}
	}
	public static String waitforURLConatinsAndReturn(String fractionURL, int timeout)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeout));
		
		try
		{
			 wait.until(ExpectedConditions.urlContains(fractionURL));
			 return driver.getCurrentUrl();
		}
		catch(TimeoutException e)
		{
			System.out.println("URL is Not Matched");
			return "-1";
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
