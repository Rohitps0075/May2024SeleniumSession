package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flash {

	static WebDriver driver;
	public static void main(String[] args) {

		driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		WebElement email=driver.findElement(By.id("input-email"));
		
	flashElement(email);

		
	}

	
	public static void flashElement(WebElement element)
	{
		String bgColor=element.getCssValue("backgroundColour");
		
		for(int i=0; i<10;i++)
		{
			changecolor("rgb(0,200,0)", element);
			changecolor(bgColor, element);
			
		}
	}
	
	private static void changecolor(String color, WebElement element)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].style.backgroundColor='"+color+"'", element);
		try
		{
			Thread.sleep(20);
		}
		catch(InterruptedException e)
		{
			
		}
	}
}
