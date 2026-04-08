package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google_search {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {

		 driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		/*
		 * from line 22 to 41 is a normal flow let's see the genric method from line 47
		 */
		
//		WebElement ele=driver.findElement(By.name("q"));
//		ele.sendKeys("selenium");
//		
//		Thread.sleep(3000);
//		
//		By Sugessions=By.xpath("//ul/li//div[@class='wM6W7d']/span");
//		List<WebElement> suggtext=driver.findElements(Sugessions);
//		
//		for(WebElement e:suggtext)
//		{
//			String text=e.getText();
//			System.out.println(text);
//			
//			if(text.contains("testing"))
//			{
//				e.click();
//				break;
//			}
//		}
//		System.out.println("clicked on the element ");
		
		
		
		By searchField=By.name("q");
		By Sugessions=By.xpath("//ul/li//div[@class='wM6W7d']/span");
		
		doSearch(searchField, "naveen automation labs ", Sugessions, "python");
		driver.quit();
		

		
	}
	
	// adding this to element util file
	

	public static void doSearch(By searchFiels, String searchValue, By Sugessions,String matchValue) throws InterruptedException
	{
		WebElement ele=driver.findElement(searchFiels);
		ele.sendKeys(searchValue);
		
		Thread.sleep(3000);
		

		List<WebElement> suggtext=driver.findElements(Sugessions);
		
		for(WebElement e:suggtext)
		{
			String text=e.getText();
			System.out.println(text);
			
			if(text.contains(matchValue))
			{
				e.click();
				break;
			}
		}
		System.out.println("clicked on the element ");
	}
}
