package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendkeysWithDisableTextField {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
		
		WebElement ele=driver.findElement(By.id("pass"));
		
//		ele.sendKeys("Rohit");// will ElementNotInteractableException

		/*
		 * when we try to send a text to disabled element then we will get element not intractable exception
		 * 
		 */
		
		ele.click(); // but when we try to click disabled element we will not get any exception and it wont click.
		
		
	}

}
