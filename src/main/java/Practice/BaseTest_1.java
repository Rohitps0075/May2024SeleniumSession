package Practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseTest_1 {

	WebDriver driver;

	@Parameters({"url","browserName"})
	@BeforeTest()
	//public void setup(String url,String browserName)
	public void setup(String url, String browserName)
	
	{
		
		switch(browserName.toLowerCase().trim())
		{
		case "chrome":
			driver=new ChromeDriver();
			break;
		case "edge":
			driver=new EdgeDriver();
			break;
			default:
			System.out.println("please pass the right browser");
			throw new RuntimeException("== invalid browser");
		}
	
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);

	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
