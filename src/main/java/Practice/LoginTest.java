package Practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest_1 {

	
	@Test
	public void getPageTitleTest()
	{
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "Account Login");
	}
	
	public void getPageURL()
	{
		String actualURL=driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("route=account/"));
	}
}
