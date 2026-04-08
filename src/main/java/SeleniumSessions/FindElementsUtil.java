package SeleniumSessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsUtil {

	static WebDriver driver;
	public static void main(String[] args) {
		/*
		 * this class is abount adding of genaric find elements method to element util
		 */
		
		
		
		
		 driver=new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		/*
		 * from line 27 to 42 it is normal way let's see the generic methods from line 47
		 */
		
//		List<WebElement>TotalnoofLinks=driver.findElements(By.tagName("a"));
//		
//		int Totlalinks=TotalnoofLinks.size();
//		
//		System.out.println(Totlalinks);
//		
//		for(WebElement e:TotalnoofLinks)
//		{
//			String text=e.getText();
//			if(text.length()!=0)
//			{
//				System.out.println(text);
//			}
//			
//		}
		By Links=By.tagName("a");
		
		List<WebElement>TotalLinks=getElements(Links);
		int linksCount=TotalLinks.size();
		System.out.println(linksCount);
		// let's creat a genric method for size() see line 69
		
		// printing count using genaric method.
		System.out.println(getElementSize(Links));
		
		// now we have to create a genaric method to print the text of the links see line 74
		
		
		//List<String> ToTLinks=getElementTextList(Links);
		
		// to print this again we need to use for each loop so better will create generic method for printing the statement. see line 94 
		
		PrintElementTextValue(Links);
		
		
		driver.quit();	
	}
	/**
	 * the below method is a genric method for find elements so make webdriver has static and global varibale so 
	 * we can access them without creating the object
	 * @param Locators
	 * 
	 * adding all the below methods to element util
	 */
	public static List<WebElement> getElements(By Locators)
	{
		return driver.findElements(Locators);
	}

	public static int getElementSize(By Locators)
	{
		return getElements(Locators).size();
	}
	
	public static List<String> getElementTextList(By Locators) {
		List<WebElement> Links=getElements(Locators);
		List<String> Links2=new ArrayList<String>();
		for(WebElement e:Links)
		{
			String Linktext=e.getText();
			if(Linktext.length()!=0)
			{
				Links2.add(Linktext);
			}
		}
		return Links2;
	}
	
	public static void PrintElementTextValue(By Locators)
	{
		List<String> TotalText=getElementTextList(Locators);
	
		for(String e:TotalText)
		{
			System.out.println(e);
		}
	}
}
