package Practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleTest extends BaseTest_1{

	
	
	@Test
	public void getPageTitleTest()
	{
		//driver.get("https://www.google.com");
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "Google");
	}
	
	@Test
	public void getPageURL()
	{
		String actualURL=driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("google"));
	}
}
