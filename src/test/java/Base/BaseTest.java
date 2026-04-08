package Base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import UITest.MyException;


public class BaseTest {

	protected WebDriver driver; // we have declare a webdriver as protected as it can be accesed outside the package and for parent and child relation ship. 
	@Parameters({"url", "browser"})
	@BeforeTest()
	public void setup(@Optional("http://www.google.com") String URL,@Optional("chrome") String browserName)//-->so when we try to google class or any class and try to execute from the class
	//them the execution will not happen because we are passing the url and browser from the xml so we have to run the test from the xml only, here @optional annotication will help to run the test from the test class
	// we need to provide the parameters for the @optional annotation.
	
	//public void setup(String URL, String browserName)
	{
		
		switch(browserName.toLowerCase().trim())
		{
		case "chrome":
			driver=new ChromeDriver();
			break;
		case "edge":
		driver=new EdgeDriver();
			break;
		case "firefox":
			driver=new FirefoxDriver();
			break;
			default:
				System.out.println("Please pass the right Browser "+browserName);
				throw new MyException("===== Invalid Browser =====");
		}
		//driver=new ChromeDriver(); ---> since i am passing the browser information from the xml
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
	}
	
	

	@AfterTest()
	public void tearDown()
	{
		driver.quit();
	}
	
}
