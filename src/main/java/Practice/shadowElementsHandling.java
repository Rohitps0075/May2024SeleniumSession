package Practice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class shadowElementsHandling {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://letcode.in/shadow");
		
		String jsPath="return document.querySelector(\"#open-shadow\").shadowRoot.querySelector(\"#fname\")";
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		
		WebElement ele=(WebElement)js.executeScript(jsPath);
		
		ele.sendKeys("Rohit shepur");
		
		
		
		

		
		
		
		
		
		
	}

}
