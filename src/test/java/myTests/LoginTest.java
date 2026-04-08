package myTests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

// Case-1
public class LoginTest {
	WebDriver driver;
	@BeforeTest()
	public void setup()
	{
		
		driver=new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	
	
	@Test
	public void pageTitleTest()
	{
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "Account Login");
	}
	
	@Test
	public void getURLTest()
	{
		String actualURL=driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("opencart/index.php?route"));
	
	}
	
	@Test
	public void getImageTest()
	{
		WebElement ele=driver.findElement(By.cssSelector(".img-responsive"));
		
		Assert.assertTrue(ele.isDisplayed());
		// asserTrue will take boolean values 
		
	}

	@AfterTest()
	public void tearDown()
	{
		driver.quit();
	}
	
	
	/*
	 * we can write all of the above in one test only why we created 3 test
	 * because as per the AAA rule each test should have only on assert 
	 * and also there another problem if the title fails then remaining url and img  will get terminated, because assert will terminate the program when the title is failed.
	 * 
	 */
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
