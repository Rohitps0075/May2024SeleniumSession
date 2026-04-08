package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollToPageUsingJS {
	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		// scroll to specific height
	//	js.executeScript("window.scrollTo(0, 800)");
		
		// scroll to end of the page
		
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		
		
		Thread.sleep(2000);
		// scroll to top of the page
		js.executeScript("window,scrollTo(document.body.scrollHight,0)");
		
		Thread.sleep(2000);
		
		// scroll to middle of the page
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight/2)");
		
		Thread.sleep(2000);
		
		// scroll to particular webElement
		
		js.executeScript("arguments[0].scrollIntoView(true)",driver.findElement(By.xpath("//span[text()='Get In Touch']")));
		
		Thread.sleep(2000);
		
		js.executeScript("arguments[0].scrollIntoView(true)",driver.findElement(By.xpath("//span[text()='Get Free Access of Advanced XPath and CSS Selector Paid Course.']")));
		
	
	
		//using generic method
		scrollPageDown();
		Thread.sleep(2000);
		scrollPageUp();
		Thread.sleep(2000);
		scrollPageDown("1000");
		Thread.sleep(2000);
		scrollPageUP("1000");
		Thread.sleep(2000);
		scrollToSpecifcElement(driver.findElement(By.xpath("//span[text()='Get In Touch']")));
		
	
	}
	
	// generic method
	
	public static void scrollPageDown()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	}
	
	public static void scrollPageUp()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(document.body.scrollHeight),0");
		
	}
	
	public static void scrollPageDown(String heightDown)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,'"+heightDown+"')");
	}
	public static void scrollPageUP(String heightUP)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo('"+heightUP+"',0)");
	}
	
	public static void scrollToSpecifcElement(WebElement element)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)",element);
		
	}
	
	
	
	
	
	
}
