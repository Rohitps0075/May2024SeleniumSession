package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait_3 {

	/*
	 * explicit wait wait(I) until(AM) implements Fluent wait(C), until(overriden
	 * method) and indiviusal methods extends webDriver wait(C) -- no methods
	 * 
	 * 
	 * fluent wait and webdriver are part of explicit wait.
	 */

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		By email = By.id("input-email77");
		By password = By.id("input-password");
		By login = By.xpath("//input[@value='Login']");

//		WebElement eleEmail = waitforElementPresence(10, email);
//		eleEmail.sendKeys("rohitps@gmail.com");

		WebElement eleEmail = waitforElementVisiblity(10, email);
		eleEmail.sendKeys("rohitps@gmail.com");
		driver.findElement(password).sendKeys("qwerty");
		driver.findElement(login).click();

		/*
		 * the presnce of element located method will check the element present in the
		 * dom or not it will not bother about the element is visibile on the web page
		 * or not
		 * 
		 * so instead of presence of element located we can go with visibility of
		 * element located.
		 * 
		 * 
		 * 
		 * the visibility of element located will check the element is presenet in the
		 * dom as well as it will check the element is visibile on the webpage.
		 * visibility means the height and width of the element should be greaterthan 0
		 */

	}

	public static WebElement waitforElementPresence(int timeouts, By Locators) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		return wait.until(ExpectedConditions.presenceOfElementLocated(Locators));

		// normal find element will return webelement
		// but this methods will return the webelement with applying wait.
	}

	public static WebElement waitforElementVisiblity(int timeouts, By Locators) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeouts));

		return wait.until(ExpectedConditions.visibilityOfElementLocated(Locators));

		// this method will return the webelement by applying wait.
	}

	public static void doclick(int timeouts, By Locators) {
		waitforElementVisiblity(timeouts, Locators).click();
	}

	public static void dosendKeys(int timeouts, By Locators, String value) {
		waitforElementVisiblity(timeouts, Locators).sendKeys(value);
	}
	
	/*
	 * what happens if we use both implicity wait and explicit wait ?
	 * 
	 * the total time will be increase
	 * there may be problem that implicit wait may not able to find the element but explicit wait able to find in this implicit wait may throw no such element exception and timeout exception.
	 * 
	 * 
	 * 
	 * 
	 * 
	 */
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
