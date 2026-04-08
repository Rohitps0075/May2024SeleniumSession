package SeleniumSessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BackForwardRefreshUsingJS {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		Thread.sleep(3000);
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("history.go(-1)");// back
		
		Thread.sleep(2000);
		
		js.executeScript("history.go(1)");//forward
		
		Thread.sleep(2000);
		
		js.executeScript("history.go(0)");//refresh
		Thread.sleep(2000);
		
		// using generic method
		goBackwithJS();
		Thread.sleep(2000);
		goForwardwithJS();
		Thread.sleep(2000);
		refreshWithJS();
		
		// using JS util
		
		javaScriptUtil jUtil=new javaScriptUtil(driver);
		
		jUtil.goBackwithJS();
		
		Thread.sleep(2000);
		
		jUtil.refreshWithJS();
		
		Thread.sleep(2000);
		
		jUtil.goForwardwithJS();
		
	}
	
	// add to JS  util
	public static void goBackwithJS()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("history.go(-1)");
	}
	
	public static void goForwardwithJS()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("history.go(1)");
	}
	public static void refreshWithJS()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("history.go(0)");
	}
}
