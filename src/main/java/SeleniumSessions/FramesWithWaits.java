package SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FramesWithWaits {
	static WebDriver driver;
	public static void main(String[] args) {


		 driver=new ChromeDriver();
		
		driver.get("https://www.londonfreelance.org/courses/frames/index.html");
		
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
//		
//		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("main"));
		
		
		//waitforFrames(10, By.xpath("//frame[@name='main']"));
		//waitforFrames(10, 2);
		//waitforFrames(10, "main");
		waitforFrames(5, driver.findElement(By.xpath("//frame[@name='main']")));
		
		System.out.println(driver.findElement(By.tagName("h2")).getText());
		
		
		
	}

	public static void waitforFrames(int timeouts, By Locators)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(Locators));
	}
	public static void waitforFrames(int timeouts, String idOrName)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(idOrName));
	}
	public static void waitforFrames(int timeouts, int index)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(index));
	}
	
	public static void waitforFrames(int timeouts, WebElement ele)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(ele));
	}
}
