package SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForAlert {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
//		
//		Alert alert=wait.until(ExpectedConditions.alertIsPresent());
//		
//		alert.accept();
//		
//		Alert alert = waitforAlertandSwitch(10);
//		alert.dismiss();
		
		
		
		//acceptAlert(10);
		//dismissAlert(10);
		String text=getAlertText(10);
		System.out.println(text);
	}

	public static Alert waitforAlertandSwitch(int timeouts) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		return wait.until(ExpectedConditions.alertIsPresent());
		// this method check the alert is present or not also to switch to the alert.
	}

	public static String getAlertText(int timeouts) {
		return waitforAlertandSwitch(timeouts).getText();
	}

	public static void acceptAlert(int timeouts) {
		waitforAlertandSwitch(timeouts).accept();
	}

	public static void dismissAlert(int timeouts) {
		waitforAlertandSwitch(timeouts).dismiss();
	}

	public static void sendKeysAlert(int timeouts, String value) {
		waitforAlertandSwitch(timeouts).sendKeys(value);
	}
}
