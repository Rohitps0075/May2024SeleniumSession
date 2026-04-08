package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFramesPractice {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver=new ChromeDriver();
		//page
		driver.get("https://selectorshub.com/iframe-scenario/");
		
		// switch to F1 to enter first crush details
		driver.switchTo().frame("pact1");
		WebElement firstCrush=driver.findElement(By.id("inp_val"));
		firstCrush.sendKeys("Testing");
		Thread.sleep(2000);
		
		// switch to F2 to enter dare for yo details
		driver.switchTo().frame("pact2");
		WebElement currentCrushName=driver.findElement(By.id("jex"));
		currentCrushName.sendKeys("Selenium");
		
		// switching to F3 to enter destinty details
		driver.switchTo().frame("pact3");
		WebElement destinty=driver.findElement(By.id("glaf"));
		destinty.sendKeys("Good Package");
		
		
//		// switching back from f3 to f2
//		// my current driver is in f3
//		driver.switchTo().parentFrame();
//		currentCrushName.sendKeys(" switched from f3 to f2");
//		
//		
//		// switching back from f2 to f1
//		// my current driver is in f2
//		driver.switchTo().parentFrame();
//		firstCrush.sendKeys(" switched from f2 to f1");
//		
		
		// my current driver is in f3. i will swich from f3 to page
		driver.switchTo().defaultContent();
		System.out.println(driver.findElement(By.tagName("h6")).getText());
		
		
		/*
		 * note, we can switch from page to f1 to f2 to f3
		 * we can't switch from page to page to f2 or f3 we have go/switch in a sequence
		 * 
		 * similarly 
		 * we can go back to immediate frame or parent
		 */
		
		driver.switchTo().frame("pact1").switchTo().frame("pact2").switchTo().frame("pact3").findElement(By.id("glaf")).sendKeys(" MethodChaining");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
