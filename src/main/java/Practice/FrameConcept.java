package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameConcept {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.londonfreelance.org/courses/frames/index.html");

		// using index
//		driver.switchTo().frame(2);
//
//		WebElement ele = driver.findElement(By.xpath("//h2[contains(text(),'Title bar')]"));
//		System.out.println(ele.getText());

		
		// using name or id
//		driver.switchTo().frame("main");
//		WebElement ele = driver.findElement(By.xpath("//h2[contains(text(),'Title bar')]"));
//		System.out.println(ele.getText());
		
		// using webElement
		
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='main']")));
		WebElement ele = driver.findElement(By.xpath("//h2[contains(text(),'Title bar')]"));
		System.out.println(ele.getText());
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
