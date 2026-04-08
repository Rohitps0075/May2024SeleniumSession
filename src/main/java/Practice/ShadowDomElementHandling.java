package Practice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ShadowDomElementHandling {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://books-pwakit.appspot.com/");
		
		String jsPath="return document.querySelector(\"book-app[apptitle='BOOKS']\").shadowRoot.querySelector(\"#input\")";
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
	
		WebElement ele=(WebElement)js.executeScript(jsPath);
		//ele.click();
		Thread.sleep(2000);
		ele.sendKeys("Hello Rohit");
		
		
		
		
	}

}
