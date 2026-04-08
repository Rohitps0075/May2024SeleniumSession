package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class frameHandling {
/**
 * frames may tag like frame or iframe
 * frame is depcreated , most of the app are using iframe only
 * the main diffrence between frame and iframe is--->frame is created under frameset means child of frameSet
 *iframe is created sepecratly means it is not created under frameset(frameset will not applicable for iframe)
 * 
 * 
 * sceanrio: fetch the text Title bar (top html) 
 * @param args
 */
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.londonfreelance.org/courses/frames/index.html");
		// there 3 way in swiching to frame
		//1. by index 
		//2. by name or id
		//3. by WebElement
		
		// let's by index
//		driver.switchTo().frame(2);
//		String textwithIndex=driver.findElement(By.tagName("h2")).getText();
//		System.out.println(textwithIndex);

		// let's see by name or id
//		driver.switchTo().frame("main");
//		String textwithNameorID=driver.findElement(By.tagName("h2")).getText();
//		System.out.println(textwithNameorID);

		
		// let's see by WebElement
		WebElement ele=driver.findElement(By.xpath("//frame[@name='main']"));
		driver.switchTo().frame(ele);
		String textwithwebElement=driver.findElement(By.tagName("h2")).getText();
		System.out.println(textwithwebElement);
		
		
		
		
		
		
		driver.quit();
	}

}
