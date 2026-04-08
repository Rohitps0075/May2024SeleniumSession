package myTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest_1 {

	WebDriver driver;

	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		driver.manage().window().maximize();

		driver.manage().deleteAllCookies();

	}

	@Test
	public void titleTest()// make practice of writing Test at the each method in @test methods
	{
		String actualTitle = driver.getTitle();

		System.out.println(actualTitle);

		Assert.assertEquals(actualTitle, "Account Login");

	}

	@Test
	public void urlTest() {
		String actualURL = driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains(".com/opencart/index.php?route"));
	}

	@Test
	public void logoTest() {
		WebElement logo = driver.findElement(By.xpath("//img[@title='naveenopencart']"));

		Assert.assertTrue(logo.isDisplayed());
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

	// the problem with this code is we have used beforeTest and after test which
	// will execute only once before executing after executing the @Test method
	// if the application crash at some point and entrire execution will fails
	// because browser will be launched only once and a executing all the test cases
	// one by one so this is not a good practice, for each and every test method we
	// need to open a fresh browser, so if application crashes this will not affect
	// the other test because the browser will launch again freshely 
	// so user before method and after method insted of before and after test.
	
	//here we can say we can't we do all the validation in one test method only
	// has we know there is AAA patter rule in unit testing , each and every test method should have only one assert statment.
	// because if title fails , all other  validations will fails.
	
	
	
	
	
	
	

}
