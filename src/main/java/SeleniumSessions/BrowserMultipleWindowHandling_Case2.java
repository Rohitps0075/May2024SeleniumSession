package SeleniumSessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserMultipleWindowHandling_Case2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		String parentID=driver.getWindowHandle();
		WebElement popButton=driver.findElement(By.xpath("//button[text()='Popup Windows']"));
		
		popButton.click();
		
		Thread.sleep(1000);

		popButton.click();
		
		Set<String> windows=driver.getWindowHandles();
		// non order based collection
		
		Iterator<String> it=windows.iterator();
		//here i am opening more then one child window and i am not sure which window will be in first segment, because set is non order based collection
		
		while(it.hasNext())// this method will check wheather the next segment is preseent or not, return type of this method is boolean
		{
			String parchiWindow=it.next();
			//System.out.println(parchiWindow+" :-id of the window");
			driver.switchTo().window(parchiWindow);
			Thread.sleep(4000);
			System.out.println(driver.getTitle());
			if(!parchiWindow.equals(parentID))// if parchiWindow id is not equal to parent window id then close that window, if id is matching then keep it open.
			{
			driver.close();
			
			}
		}
		driver.switchTo().window(parentID);// we need to swicth back to parent page, to perform our next validations in the main page.
		System.out.println(driver.getTitle()+"  :-Parent Page Title.");
	}

	// in case 
	// first we get the pagrent id once we lanch the url
	// the in whild loop we are specifying the condition that if any of the window id is not equal to parent window, then close that window.
	// so problem solved.
}
