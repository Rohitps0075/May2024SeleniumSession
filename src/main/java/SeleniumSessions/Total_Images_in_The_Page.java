package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Total_Images_in_The_Page {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		List<WebElement>imgList=driver.findElements(By.tagName("img"));
		
		int Total_images=imgList.size();
		
		System.out.println(Total_images);// 61 total images in the page.
		
		for(WebElement e:imgList)
		{
	String attributevalue=e.getAttribute("src");
	System.out.println(attributevalue);
	
		}
		
		
		
		
		driver.quit();
		
	}

}
