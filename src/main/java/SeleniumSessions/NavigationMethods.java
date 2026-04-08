package SeleniumSessions;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationMethods {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com");
		System.out.println(driver.getTitle());

		Thread.sleep(1000);
		
		//driver.navigate().to("https://www.amazon.com");
		driver.navigate().to(new URL("https://www.amazon.com"));//overloaded method.
		
		//driver.get("https://www.amazon.com");
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		
		driver.navigate().back();
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		
		driver.navigate().forward();
		System.out.println(driver.getTitle());
		
		driver.navigate().refresh();
		
		driver.navigate().to(new URL("") );
		
		driver.quit();
		
		
		/*
		 * there is no much diffrence between get and to methods to method is internally calling get method
		 * even with get methods we can perform back and forth activity
		 * the only diffrence is to() is a overloaded method, that we can pass a string type of url or we can pass the URL type of url(this will be converted in 
		 * string using valueof method interbnally)
		 * 
		 * 
		 * 
		 * 
		 */
	}

}
