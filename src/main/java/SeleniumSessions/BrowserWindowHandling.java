package SeleniumSessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindowHandling {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/windows");
		
		// note if the element contains target=_blank then when we click on this element a new window or tab will open(means child window)
		driver.findElement(By.linkText("Click Here")).click();
		
		Set<String>parentChild=driver.getWindowHandles();
		// set is a non order based collection and it doesn't allows duplicates
		
		//since set is not a order based collection we need to use the iterator() to featch the parent and child id's
		
		Iterator<String> it=parentChild.iterator();// Iterator is interface and iterator() is a abstract class.
		// when we create this the it will be created just above the 1st segment.
		// so we have to move to 1st segment using below
		
		String parentID=it.next();// will be moved to parent and we can featch id now
		System.out.println(parentID);
		
		
		
		String childID=it.next();// will be moved to child and we can featch id of child now
		System.out.println(childID);
		
		//now the driver will be in page we need to switch the driver from page to child page....see below
		
		driver.switchTo().window(childID);// now the driver is in child page
		String childTitle=driver.getTitle();
		System.out.println(childTitle+" :-Child window Title");
		driver.close();// once we close the child window/tab the driver will be lost(just assuming), we need to swicth the control of driver back to page...see below
		
		driver.switchTo().window(parentID);// now driver is switched back to page
		String parentTitle=driver.getTitle();
		System.out.println(parentTitle+" :-Parent window Title");
		
		
		
		
	}

}
