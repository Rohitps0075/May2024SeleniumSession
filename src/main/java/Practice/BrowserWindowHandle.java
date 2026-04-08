package Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindowHandle {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/windows");
		
		driver.findElement(By.xpath("//a[text()='Click Here']")).click();
		
		Set<String> wins=driver.getWindowHandles();
		//set is a non order based collection , it will not allows duplicates
		
		// so we need to use iterator
		
	Iterator<String> it=wins.iterator();
		
	String parentID=it.next();
		System.out.println(parentID);
		
		String childID=it.next();
		System.out.println(childID);
		
		
		driver.switchTo().window(childID);
		
		System.out.println(driver.getTitle()+" :- Child Window Title");
		System.out.println(driver.getCurrentUrl()+" :- Child Window URL");
		
		driver.close();// close child window;
		
		//driver lost so switch back to parent
		
		driver.switchTo().window(parentID);
		
		System.out.println(driver.getTitle()+" :- Parent Window Title");
		System.out.println(driver.getCurrentUrl()+" :- Parent Window URL");
		
	}

}
