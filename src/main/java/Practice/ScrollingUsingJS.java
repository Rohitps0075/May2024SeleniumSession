package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingUsingJS {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("window.scrollTo(0,800)");
		
		Thread.sleep(1500);
		
		js.executeScript("window.scrollTo(800,0)");
		
		Thread.sleep(1500);
		
		// scroll to bottom of the page
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		
		Thread.sleep(1500);
		
		// scroll to top of the page
		js.executeScript("window.scrollTo(document.body.scrollHeight,0)");
		Thread.sleep(1500);
		
		// scroll to specific element
		WebElement ele=driver.findElement(By.xpath("//h2[text()='Visitors']"));
		
		js.executeScript("arguments[0].scrollIntoView(true)",ele);
		
		Thread.sleep(1500);
		
		js.executeScript("arguments[0].style.border='3px solid red'",ele);
		
		
	}

}
