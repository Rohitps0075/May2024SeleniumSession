package SeleniumSessions;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserUtil {
	
	WebDriver driver; // since it is global variable no need to declare the value
	
	/**
	 * this method is used to initilize the browser.
	 * @param browserName
	 * @return this will return the driver
	 */
	
	public WebDriver initilizeBrowser(String browserName)
	{
		
		System.out.println("Browser name is "+browserName);
	
		switch (browserName.trim().toLowerCase()) {
		case "chrome":
			driver=new ChromeDriver();
			break;
		case "firefox":
			driver=new FirefoxDriver();
			break;
		case "edge":
			driver=new EdgeDriver();
			break;

		default:
			System.out.println("Please pass the right Browser ");
			throw new BrowserException("=====Invalid Browser=====");// this will throw our own exception if the we pass the invalid browser
			
		}
		return driver;
	}
	
	/**
	 * this method will launch the url, if the url does not have http in the beigning them it will throw our own exception.
	 *  
	 * @param url
	 */
	
	public void luanchURL(String url)
	{
		if(url.indexOf("http")!=0 || url.length()==0)
		{
			System.out.println("please pass the correct URL");
			throw new BrowserException("==========Incorrect URL==============");
		}
		driver.get(url);
	}
	public void luanchURL(URL url)
	{
		
		driver.navigate().to(url);
	}

	/**
	 * this method will help the get the title of the page and will return the value
	 * @return
	 */
	public String getPageTitle()
	{
		return driver.getTitle();
	}
	
   /**
    * this method will return the url of the page
    * @return
    */
	public String getPageURL()
	{
		return driver.getCurrentUrl();
	}
	/**
	 * this method will quit the browser
	 */
	public void quitBrowser()
	{
		driver.quit();
	}
	/**
	 * this method will close the browser.
	 * 
	 */
	public void closeBrowser()
	{
		driver.close();
	}
	
	
	
}
