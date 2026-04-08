package Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindowHandel {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/windows");
		
		driver.findElement(By.linkText("Click Here")).click();
		
		//once we click the control will still on the parent page we need to switch the control from parent to child window.
		
		
		Set<String> handels=driver.getWindowHandles();

		Iterator<String> it=handels.iterator();
		String parentWindowID=it.next();
		
		String childWindowID=it.next();
		
		System.out.println(parentWindowID);
		System.out.println(childWindowID);
		
		driver.switchTo().window(childWindowID);
		
		String childTitle=driver.getTitle();
		System.out.println(childTitle);
		
		driver.close();
		
		driver.switchTo().window(parentWindowID);
		
		String parentTile=driver.getTitle();
		
		System.out.println(parentTile);
		
		
	}

}
