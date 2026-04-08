package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class frameshandling {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.londonfreelance.org/courses/frames/index.html");
		//by index
		//driver.switchTo().frame(2);
		
		//by name or id
		//driver.switchTo().frame("main");
		
		// by webElement
		WebElement ele=driver.findElement(By.xpath("//frame[@src='top.html']"));
		driver.switchTo().frame(ele);
		
		WebElement header=driver.findElement(By.xpath("//h2[text()='Title bar ']"));
		System.out.println(header.getText());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
