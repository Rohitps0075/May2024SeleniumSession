package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class googlLanguage {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		List<WebElement> Langlist=driver.findElements(By.xpath("//div[@id='SIvCob']/a"));

		int count=Langlist.size();
		
		System.out.println(count);
		
		
		for(WebElement e: Langlist)
		{
			String text=e.getText();
			System.out.println(text);
			
			if(text.contains("ಕನ್ನಡ"))
			{
				e.click();
				break;
			}
		}
		
	}

}
