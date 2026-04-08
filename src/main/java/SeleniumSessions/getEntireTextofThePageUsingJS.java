package SeleniumSessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getEntireTextofThePageUsingJS {

	static WebDriver driver;
	

	public static void main(String[] args) {

		driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		String innerText=js.executeScript("return document.documentElement.innerText").toString();
		System.out.println(innerText);
		
		
		// using generic method
		
		System.out.println(getPageInnerText());
		
	}

	public static String getPageInnerText()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		return js.executeScript("return document.documentElement.innerText").toString();
	}
	
	
	
}
