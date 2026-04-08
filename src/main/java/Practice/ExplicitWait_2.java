package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait_2 {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		By email = By.id("input-email");
		By passWord = By.id("input-password");
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement eleEmail=wait.until(ExpectedConditions.visibilityOfElementLocated(email));
		
		WebElement elepassword = waitforElementVisibility(10, passWord);
		
		eleEmail.sendKeys("rohitps@gmail.com");
		elepassword.sendKeys("qwerty");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
	}

	
	public static WebElement waitforElementVisibility(int timeouts,By Locators)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(timeouts));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(Locators));
	}
	
	
	
	
}
