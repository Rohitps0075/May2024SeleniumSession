package UITest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseTest;

public class OpencartLoginPageTest extends BaseTest{
	
	@DataProvider
	public Object[][] getSearchData()
	{
	return new Object[][] {
		{"macbook", "MacBook Pro"},
		{"imac","iMac"},
		{"samsung", "Samsung Galaxy Tab 10.1"},
		{"samsung", "Samsung SyncMaster 941BW"}
	};
	
	
	}

	@Test(dataProvider="getSearchData")
	public void searchTest(String searchKey, String productName)
	{
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.findElement(By.cssSelector("input.form-control.input-lg")).sendKeys(searchKey);
		driver.findElement(By.cssSelector(".input-group-btn")).click();
		driver.findElement(By.linkText(productName)).click();
		String header=driver.findElement(By.tagName("h1")).getText();
		System.out.println(header);
		Assert.assertEquals(header,productName);
	}
	
	
	
	

}
