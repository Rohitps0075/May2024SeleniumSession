package Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserMultipleWindowHandel_practice_2 {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
						
		driver.get("https://www.orangehrm.com/en/30-day-free-trial");

		//driver.findElement(By.xpath("//footer//a[contains(text(),'Careers')]")).click();
		
		Actions act=new Actions(driver);
		act.click(driver.findElement(By.xpath("//footer//a[contains(text(),'Careers')]"))).perform();
		Set<String> handles_1=driver.getWindowHandles();
		Iterator<String> it=handles_1.iterator();
		
		String parentID=it.next();
		String childID =it.next();
		
		driver.switchTo().window(childID);
		
		System.out.println(childID);
		System.out.println(driver.getTitle());
		driver.close();
		
		driver.switchTo().window(parentID);
		
		System.out.println(driver.getTitle());
		
	
		
		
		
	}

}
