package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrameHandling {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://selectorshub.com/iframe-scenario/");
		
		// switching to first frame
		driver.switchTo().frame("pact1");
		
		driver.findElement(By.id("inp_val")).sendKeys("Automation");
		
		// switching to second frame
		driver.switchTo().frame("pact2");
		
		driver.findElement(By.id("jex")).sendKeys("Testing");
		
		// switching to 3rd frame
		driver.switchTo().frame("pact3");
		
		driver.findElement(By.id("glaf")).sendKeys("Good Package");
		
//		// now switching to 2nd frame from 3rd frame
//		driver.switchTo().parentFrame();
//		driver.findElement(By.id("jex")).sendKeys(" switched from 3 to 2");
//		
//		// now switching to 1st frame from 2nd frame.
//		driver.switchTo().parentFrame();
//		driver.findElement(By.id("inp_val")).sendKeys(" switched from 2 to 1");
		
		
		// now driver is in frame3 need to swicth to page
		driver.switchTo().defaultContent();
		System.out.println(driver.findElement(By.tagName("h6")).getText());
		
		/*
		 * note
		 * we can switch
		 * from page--f1--f2--f3
		 * f3--f2 (parentFrame)
		 * f2--f1(parentFrame)
		 * f1--page(parentFrame)
		 * f3--page(defaultContent)
		 * 
		 * we can't switch
		 * 
		 * f3--f1
		 * f2--page
		 * 
		 * 
		 */
	}

}
