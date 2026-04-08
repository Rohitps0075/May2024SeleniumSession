package UITest;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class GoogleTest extends BaseTest{

	@Test(priority=1)
	public void pageTitleTest()
	{
		//driver.get("https://www.google.com");// for time being we are launching the url in test only.
		// now lets pass the url from xml file , since passing the url from xml file i am commuting out get method
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "Google");
	}
	
	@Test (priority=2)
	public void getURLTest()
	{
		String actualURL=driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("google"));
	
	}
	
	
	
	
}
