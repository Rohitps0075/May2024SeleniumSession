package Practice;

import java.time.Duration;
import java.util.NoSuchElementException;


import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitConcept {

	public static void main(String[] args) {

		/*
		 * Fluent wait concept
		 * 
		 * 
		 * wait is a interface and it has a until method which abstract in nature
		 * 
		 * fluent is a class which inherite the properties form wait interface and will
		 * overrride the untilmethods which also has indivisaula methods
		 * 
		 * webdriver wait is class which extends all the properties of fluent class
		 */

		WebDriver driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		// webdriver--is a input type
		// driver--> on which entity we are applying the fluent wait , here we are apply
		// on driver.

		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
								.withTimeout(Duration.ofSeconds(10))
										.pollingEvery(Duration.ofSeconds(10))
												.ignoring(NoSuchElementException.class)// upto 10 sec don't give the or please ignore the exception
														.withMessage("== element is not found ==");
		
		WebElement email=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")));
		email.sendKeys("rohitps@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("qwerty");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		try
		{
		boolean flag=wait.until(ExpectedConditions.titleContains("My Account"));
		System.out.println(flag);
		
		}
		catch(TimeoutException e)
		{
			System.out.println("title is not matching");
		}
		
	}
}
