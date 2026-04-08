package myTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest_1_Case2 {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	}

	@Test
	public void titleTest()
	{
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "Account Login");
	}
	
	@Test
	public void urlTest()
	{
		String actualURL=driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains(".com/opencart/index.php?route"));
	}
	
	@Test
	public void logoTest()
	{
		WebElement logo=driver.findElement(By.xpath("//img[@title='naveenopencart']"));
		Assert.assertTrue(logo.isDisplayed());
		
	}
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}



/*
 * in this example browser will launch freshly for each and every test methods and validations will be done and there is no dependence 
 * in case of application crach it will not affect the other test cases.
 * 
 * 
 * 
 * the case 1 take less time and case 2 take more time but the pass percentage will be good in case 2 compared to case 1
 * 
 * 
 * 
 */










}

