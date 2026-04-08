package Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class windowPOPUP {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		driver.get("https://www.qaplayground.com/practice/window");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0.100)");
		
		//driver.findElement(By.xpath("//a[text()='Click Here']")).click();
		Actions act=new Actions(driver);
		act.click(driver.findElement(By.xpath("//button[contains(text(),'Open Home Page')]"))).perform();
		
		Set<String>windows=driver.getWindowHandles();
		Iterator<String> it=windows.iterator();
		
		String parentID=it.next();
		System.out.println(parentID);
		String childID=it.next();
		System.out.println(childID);
		
		
		driver.switchTo().window(childID);
		String	childWindowTitle=driver.getTitle();
		System.out.println(childWindowTitle);
		driver.close();
		
		driver.switchTo().window(parentID);
		String parentWindowTitle=driver.getTitle();
		System.out.println(parentWindowTitle);		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
