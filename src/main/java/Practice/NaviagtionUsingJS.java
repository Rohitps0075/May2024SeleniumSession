package Practice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NaviagtionUsingJS {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		Thread.sleep(1500);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		Thread.sleep(1500);
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("history.go(-1)");//back--google
		
		Thread.sleep(1500);
		
		js.executeScript("history.go(1)");//forward---automation
		
		Thread.sleep(1500);
		
		js.executeScript("history.go(0)");
		
		Thread.sleep(1500);
		
		js.executeScript("document.body.style.zoom='200%'");
	}

}
