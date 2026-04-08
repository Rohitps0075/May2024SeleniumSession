package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkElementPresent {

	public static void main(String[] args) {

		/*
		 * to check element presenr or not we have a method called is isdispalyed, but there is problem with is displayed method.
		 * 
		 * so we can use fined elements method and count of the element is =1 so we can make sure that the element is present.
		 */
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
	List<WebElement> ele=	driver.findElements(By.id("input-email"));
		
	if(ele.size()==1)
	{
		System.out.println("element is present");
	}
	else
	{
		System.out.println("element is not present");
	}
	
		
		
	}

}
