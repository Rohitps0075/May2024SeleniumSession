package SeleniumSessions;

import javax.management.RuntimeErrorException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowser {
	
	static WebDriver driver=null;
	public static void main(String[] args) {
		
		String Browser="open";
		//WebDriver driver=null;
		
		switch (Browser.trim().toLowerCase()) {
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
			System.out.println("Please pass the right browser "+Browser);
			throw new BrowserException("====Invalid Browser ====");
			//break;
		}
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		String title=driver.getTitle();
		System.out.println(title);
		String url=driver.getCurrentUrl();
		System.out.println(url);
		driver.quit();

	}

}
