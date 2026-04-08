package Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowHandles {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		String parentID=driver.getWindowHandle();
		
		By popUP=By.cssSelector("#PopUp");
		
		driver.findElement(popUP).click();
		Thread.sleep(1000);
		driver.findElement(popUP).click();
		
		Set<String> wins=driver.getWindowHandles();
		//set is non order based collection, it will not allow duplicates
		// so use iterator
		
		Iterator<String> it=wins.iterator();
		
		//since multiple windows are opened we are not sure which window will be in the segment on
		// so interator will be create just above the first segment
		
		while(it.hasNext())// this will check wheather we have next window will give boolean value
		{
			String winID=it.next();
			driver.switchTo().window(winID);
			System.out.println(driver.getTitle());
			if(!winID.equals(parentID))
			{
			driver.close();
			}
			Thread.sleep(3000);
		}
		driver.switchTo().window(parentID);
		System.out.println(driver.getTitle()+" :-title of the parent");
		
	}

}
