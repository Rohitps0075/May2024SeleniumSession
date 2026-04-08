package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_all_the_links_and_print_linksText_and_hrefValue {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		
		List<WebElement> LinksList=driver.findElements(By.tagName("a"));
	
		int Linkscount=LinksList.size();
		
		System.out.println(Linkscount);
		
		int count=0;
		for(WebElement e:LinksList)
		{
			String textvalue=e.getText();
			
			if(textvalue.length()!=0)
			{
				
				
				System.out.println(count+":"+textvalue+"="+e.getAttribute("href"));	
			}
			count++;
		}
		
		
	}

}
