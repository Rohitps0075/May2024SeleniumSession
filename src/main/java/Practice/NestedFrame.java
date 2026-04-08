package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrame {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		driver.get("https://selectorshub.com/iframe-scenario/");
	
		driver.switchTo().frame("pact1");
		
		driver.findElement(By.id("inp_val")).sendKeys("testing");
		
		driver.switchTo().frame("pact2");
		
		driver.findElement(By.id("jex")).sendKeys("Selenium");
		
		driver.switchTo().frame("pact3");
		
		driver.findElement(By.id("glaf")).sendKeys("Good package");
		
		// now driver is in frame last from
//		// 3 to 2
//		driver.switchTo().parentFrame();
//		// now driver is in frame 2 
//		
//		driver.findElement(By.id("jex")).sendKeys(" driver switched to frame 2");
//		
//		// 2 to 1
//		
//		driver.switchTo().parentFrame();
//		driver.findElement(By.id("inp_val")).sendKeys(" driver switched to frame 1");
//		
		
		// from 3 to default content
		driver.switchTo().defaultContent();
		String header=driver.findElement(By.xpath("//h6[contains(text(),'iframe and nested iframes')]")).getText();
		System.out.println(header);
		
		
		/* 3-2
		 * 2-1
		 * 1-main page
		 * 
		 */
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
