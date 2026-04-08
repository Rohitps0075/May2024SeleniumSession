package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElement {

	public static void main(String[] args) {

	// get all the links present in the page and print them
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		List<WebElement> LinksList=driver.findElements(By.tagName("a"));
		
		int LinkCount=LinksList.size();
		System.out.println(LinkCount);// 81 so total links avilable in the page is 81
		
		
		for(int i=0;i<LinkCount;i++)
		{
			String text=LinksList.get(i).getText();
			System.out.println(text);
		}
		
		
		System.out.println("=============================================");
	
		// from line 27 to 31, in the console we can see some blank text also, that is some links may not have the text values 
		//so now i want the links which has only text value --print it see below example.
		
	
		for(int i=0; i<LinkCount; i++)
		{
		
		String value=LinksList.get(i).getText();
		
		if(value.length()!=0)
		{
			System.out.println(i+"="+value);
		}
		
		}
		

		System.out.println("===================For each loop==========================");
		
		// using for each loop
		
		for(WebElement e:LinksList)
		{
			System.out.println(e.getText());
		}
		
		
		System.out.println("===================For each loop without blank text==========================");
		//  index value print and remove the blank link text value
		
		int count=0;
		for(WebElement e: LinksList)
		{
			String TText=e.getText();
			
			if(TText.length()!=0)
			{
				System.out.println(count+"="+TText);
				
			}
			count++;
		}
		
		
		
		driver.quit();
		
		
		
	}

}
