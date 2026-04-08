package UITest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class LoginTest extends BaseTest {

	@Test (priority=1)
	public void pageTitleTest()
	{
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");// for time being we are launching the url in test only.
		// now lets pass the url from xml file , since passing the url from xml file i am commuting out get method
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "Account Login");
	}
	
	@Test (priority=2)
	public void getURLTest()
	{
		String actualURL=driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("opencart/index.php?route"));
	
	}
	
	@Test (priority=3)
	public void getImageTest()
	{
		WebElement ele=driver.findElement(By.cssSelector(".img-responsive"));
		
		Assert.assertTrue(ele.isDisplayed());
		// asserTrue will take boolean values 
		
	}

	
}
