package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisabledTextField {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].scrollIntoView(true)",driver.findElement(By.cssSelector("div.widget-content>input[id='tb2'")));
		
		
		
//		String jspath="return document.querySelector(\"div.widget-content>input[id='tb2'\")";
//		
//	WebElement ele=(WebElement)	js.executeScript(jspath);
//		
//	ele.sendKeys("Rohit shepur");
//	
		
		js.executeScript("arguments[0].value='Rohit Shepur'",driver.findElement(By.cssSelector("div.widget-content>input[id='tb2'")));
		
	}

}
