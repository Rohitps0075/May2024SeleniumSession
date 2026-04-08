package Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindowHandel_Practice_3 {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.qaplayground.com/practice/window");
		
		driver.findElement(By.xpath("//button[text()='Open Home Page']")).click();
		
		Set<String> handles=driver.getWindowHandles();
		//set is not order based collection and duplicates are not allowed.
		
		Iterator<String> it=handles.iterator();
		
		String parentID=it.next();
		System.out.println(parentID);
		
		String childID=it.next();
		System.out.println(childID);
		
		driver.switchTo().window(childID);
		
		System.out.println(driver.getTitle()+" --Child Window title");
		
		driver.close();
		// now we need to switch the control back to parent
		
		driver.switchTo().window(parentID);
		
		System.out.println(driver.getTitle()+" --Parent Window title");
	}

}
