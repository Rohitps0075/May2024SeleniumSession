package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class How_get_the_value_entered_in_the_text_field {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		// here we are entering the value inside the text field
		WebElement ele=driver.findElement(By.id("input-firstname"));
		ele.sendKeys("Rohit Shepur");
		
		
		// now fetching the value that we entered
		
		String enteredText=ele.getAttribute("value");// here we are fetching the value that we entered previously here we have to pass value 
		
		System.out.println(enteredText);
		
		
		Thread.sleep(3000);
		
		driver.quit();
		

		
		
	}

}
