package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class pollingPeriod_sleepTime_intervalPeriod {

	static WebDriver driver;
	public static void main(String[] args) {


		/*
		 * polling period or sleep period or interval period
		 * 
		 * when we use WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		 *
		 *WebElement email=wait.until(ExpectedConditions.visibilityofElementLocated(locator));
		 * email.sendkeys("Rohit");
		 * 
		 * for example we have given the wait period as 10 sec (lets assume the element is not present in page and dom)
		 * in this case the webdriver wait will send the request to the server and from server the request will be sent to broswer,
		 * element not found so again after 500mill seconds new reqest will be sent again after 500ms again after 500ms thsi will continue uitil the time gets over after that
		 * the webdriver wait will throw NSE and time out execption and will tell tried for 10 sec with 500ms interval time
		 * 
		 * the duration between one request to another request is 500ms
		 * the default sleep time ot pollwing pwriod ot interval time is 500 MS 
		 */
	
	}
	
	public static void waitforElementVisibile(int timeouts, int sleepTime, By Locators)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(timeouts),Duration.ofSeconds(sleepTime));
		wait.until(ExpectedConditions.visibilityOfElementLocated(Locators));
		
		
		// this method will return the webelement by applying wait and also it has custom polling time.
	}
	
	
	public static void waitforElementandClick(int timeouts,By Locators)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(timeouts));
		
		wait.until(ExpectedConditions.elementToBeClickable(Locators));
		
		/*
		 * this elementToBeClickable() will check the element is visiable and  enable or not then do the click action.
		 * 
		 */
	}

}
