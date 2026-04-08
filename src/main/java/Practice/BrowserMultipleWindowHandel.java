package Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserMultipleWindowHandel {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.orangehrm.com/");
		String ParentID=driver.getWindowHandle();
		
		WebElement PR=driver.findElement(By.xpath("//footer//a[contains(text(),'Press Releases')]"));
		WebElement HRD=driver.findElement(By.xpath("//footer//a[contains(text(),'HR Dictionary')]"));
		WebElement AO=driver.findElement(By.xpath("//footer//a[contains(text(),'E-Books')]"));
		WebElement HP=driver.findElement(By.xpath("//footer//a[contains(text(),'Help Portal')]"));
		
		Actions act=new Actions(driver);
		
		act.click(PR).perform();
		act.click(HRD).perform();
		act.click(AO).perform();
		act.click(HP).perform();
		
		Set<String> handles=driver.getWindowHandles();
		// here we are not sure where exactly the parent window is because set is not order based collection
		
		Iterator<String> it=handles.iterator();
		
		while(it.hasNext())// this will check wheather the next segment id present or not
		{
			String windowID=it.next();
			driver.switchTo().window(windowID);
			System.out.println(driver.getTitle());
			Thread.sleep(2000);
			if(!windowID.equals(ParentID))
			{
			driver.close();
			}
			
		}
		driver.switchTo().window(ParentID);
		System.out.println(driver.getTitle());
	}

}
