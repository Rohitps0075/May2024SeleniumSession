package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class drawBorder {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	
		WebElement FN=driver.findElement(By.id("input-email"));
	
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].style.border='3px solid red'",FN);
		
	WebElement element=driver.findElement(By.xpath("(//div[@class='well'])[2]"));
		
	drawborder(element);
	
	js.executeScript("document.body.style.zoom='400%'");
		
	}
	
	public static void drawborder(WebElement element)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].style.border='3px solid red'", element);
	}
}
