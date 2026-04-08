package Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserWindowHandel_Practice_2 {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver=new ChromeDriver();
		
		
		driver.get("https://www.qaplayground.com/practice/window");
		
		Thread.sleep(3000);
	//	driver.findElement(By.linkText("Click Here")).click();
		Actions act=new Actions(driver);
	
		act.click(driver.findElement(By.xpath("//button[text()='Open Home Page']"))).perform();
		
		Set<String>handles=driver.getWindowHandles();
		
		Iterator<String> it=handles.iterator();
		
		String ParentId=it.next();
		System.out.println(ParentId);
		String ChildID=it.next();
		System.out.println(ChildID);
		
		driver.switchTo().window(ChildID);
		
		System.out.println(driver.getTitle());
		
		driver.close();
		
		driver.switchTo().window(ParentId);
		
		System.out.println(driver.getTitle());
		
		
	}

}
