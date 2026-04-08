package Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleWindowHandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/30-day-free-trial");
		String ParentID=driver.getWindowHandle();
//		
//
//		act.sendKeys(Keys.END).perform();
//		Thread.sleep(3000);
		
		WebElement ele1=driver.findElement(By.xpath("//footer//a[contains(text(),'Press Releases')]"));
		WebElement ele2=driver.findElement(By.xpath("//footer//a[contains(text(),'News Articles')]"));
		WebElement ele3=driver.findElement(By.xpath("//footer//a[contains(text(),'CS & Support')]"));
		WebElement ele4=driver.findElement(By.xpath("//footer//a[contains(text(),'E-Books')]"));
		
		Actions act=new Actions(driver);
	
		act.click(ele1).perform();
		System.out.println("click");
		act.click(ele2).perform();
		act.click(ele3).perform();
		act.click(ele4).perform();
	
		Set<String> parentChildwindows=driver.getWindowHandles();
		
		Iterator<String>it=parentChildwindows.iterator();
		
		while(it.hasNext())
		{
			String windowid=it.next();
			System.out.println(windowid);
			driver.switchTo().window(windowid);
			System.out.println(driver.getTitle());
			
			if(!windowid.equals(ParentID))
			{
			driver.close();
			}
		
		}
		driver.switchTo().window(ParentID);
		System.out.println("#################");
		System.out.println("                 ");
		System.out.println("#################");
		System.out.println("                 ");
		
		System.out.println(driver.getTitle()+" parent window title");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
