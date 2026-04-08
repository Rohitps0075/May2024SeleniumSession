package SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TitleContainsWait {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		String title = waitforTitleandReturn(10, "Register");
		System.out.println(title);

		
		String url=waitforPageURLandReturn(10, "rohit");
		System.out.println(url);
	}

	public static String waitforTitleandReturn(int timeouts, String expectedTitle) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeouts));

		try {
			wait.until(ExpectedConditions.titleContains(expectedTitle));
			return driver.getTitle();
		} catch (TimeoutException e) {
			System.out.println("title is not matching");
			return null;
		}
	}
	
	public static String waitforPageURLandReturn(int timeouts, String expectedURL)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		
		try {
			wait.until(ExpectedConditions.urlContains(expectedURL));
			return driver.getCurrentUrl();
		}
		catch(TimeoutException e)
		{
			System.out.println("URL is not matching");
			return null;
		}
		
		
	}

}
