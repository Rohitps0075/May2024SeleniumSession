package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		By email = By.id("input-email");
		By passWord = By.id("input-password");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement eleEmail=wait.until(ExpectedConditions.presenceOfElementLocated(email));
		eleEmail.sendKeys("rohitps@gmail.com");
		driver.findElement(passWord).sendKeys("qwerty");
		driver.findElement(By.xpath("//input[@value='Login']")).click();

	}

	public static WebElement waitforElementPresence(int timeouts, By Locators)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		
		
		return wait.until(ExpectedConditions.presenceOfElementLocated(Locators));
		
		
		
	}
	/*here the webdriver wait will wait until the element found within 10 sec if element not found then will throw no such element exeception and time out exception
	 * if the element is found with in 10sec for example 2sec then the 8sec will be cancled.
	 * 
	 * what is problem with presence of element located
	 * the presence of element locatoed the element is present on the DOM or not it will not bother about the element is visiable in the web page or not.
	 *  so insted of using presence of element located
	 *  we can use visibiltyofelementlocatedBy method.
	 */
}
