package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProviderConcept extends BaseTest_1{

	@DataProvider
	public Object[][] testData() {

		return new Object[][] {

				{ "macbook", "MacBook Pro" }, { "samsung", "Samsung Galaxy Tab 10.1" }, { "imac", "iMac" }

		};

	}

	@Test(dataProvider = "testData")
	public void searchProducts(String searchText, String ProductName) {
		//WebDriver driver = new ChromeDriver();
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.findElement(By.xpath("//input[@placeholder='Search']")).clear();
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys(searchText);
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.linkText(ProductName)).click();
		String actualheader = driver.findElement(By.tagName("h1")).getText();
		Assert.assertEquals(actualheader, ProductName);

	}

}
