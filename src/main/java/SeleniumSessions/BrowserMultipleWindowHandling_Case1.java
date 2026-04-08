package SeleniumSessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserMultipleWindowHandling_Case1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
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
			System.out.println(parchiWindow+" :-id of the window");
			driver.switchTo().window(parchiWindow);
			Thread.sleep(4000);
			System.out.println(driver.getTitle());
			driver.close();
		}
		
		// the problem with this code is here along with child window parent window also closed this should not happen
		// we need to alter the code see case-2
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
