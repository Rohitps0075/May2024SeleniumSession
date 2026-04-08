package myTests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest_Case2 {
	WebDriver driver;
	
	@BeforeMethod()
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

	@AfterMethod()
	public void tearDown()
	{
		driver.quit();
	}
	
	/*
	 * in case-1 i have used before test and after test, where these will execute only once, so once browser will launch and url will entered and all the test methods will get executed
	 * 
	 * in case-2 i have used before and after method, where before and and after methods will execute each and every time before executing test method and after executing test methods.
	 * 
	 * here the issue with case-1 is for example we have 100 test cases and while runing 11 test case, the browser got crashed or the application got crashed so the test from 12 to 100 will get skiped 
	 * becuase we are using before and after test so on one is there to launch the browser and url again, so here the execution count will be less or persentage will be less
	 * 
	 * 
	 * but in case 2 we are using before and after method where these will execute before executing the each and every test method and after executing each and every test methods
	 * so if any issue happened in between of the execution, there will be no harm for the other test cases because we are launching the freash browser and url.
	 * 
	 * 
	 * case-1 can be used in case of sanity testing or in case where the navigation is very less(like we are validation only home page etc)
	 * case-1 can be used for regressions or where there is more navigations.
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 */
	
}
