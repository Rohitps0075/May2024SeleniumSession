package SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForTitle {
	static WebDriver driver;
	public static void main(String[] args) {

		 driver=new ChromeDriver();
		
		driver.get("https://www.google.com");
		
		String title=driver.getTitle();// this method will not wait it will give the title immediatly, problem with this is for example insted of google it showing as loading.. means still title not dispalyed correct but get titke method will give o/p as loading.. which is not expected.
	
		System.out.println(title+" :- title featched using get Title method");
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		//scenario-1 with correct expected value
//		boolean flag=wait.until(ExpectedConditions.titleIs("Google"));// this will give true or false boolean value
//		System.out.println(flag);
		
//		// scenario-2 with incorrect expected value
//			if(wait.until(ExpectedConditions.titleIs("Googl")))
//			{
//		
//				System.out.println(driver.getTitle());
//				
//			}
//		
//			else
//			{
//				System.out.println("Title is not Matched");
//			}
//		
		/*
		 *  in scenario-2 i have given the wrong expected value i.e Googl, so here i will get timeout exception because 
		 *  within 10sec we are not able to featch the title, and here else part will not be executed.
		 *  we need to handle this or else we will get exception when we run
		 *  
		 *  see below how it was handled
		 */
			
//			try {
//				wait.until(ExpectedConditions.titleIs("Googl"));
//			}
//			catch(TimeoutException e)
//			{
//				System.out.println("Title not Matched");
//			}
//			// this will wait for 10sec then catch block statment will be excuted no exception occurs.
			
			
			
			
			//using genaric method
		String title_g=getPageTitle("Google", 10);
	
		System.out.println(title_g);
	}
	// genaric method for get title
	
	public static Boolean waitForTitle(String expectedTitle,int timeout)
	{
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(timeout));
		
		try
		{
			return wait.until(ExpectedConditions.titleIs(expectedTitle));
		}
		catch(TimeoutException e)
		{
			System.out.println("Title is not Matched");
			return false;
		}	
	}
	public static String getPageTitle(String expectedTitle, int timeout) {

		if(waitForTitle(expectedTitle, timeout))
		{
			return driver.getTitle();
		}
		else
		{
			return "-1";
		}	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
