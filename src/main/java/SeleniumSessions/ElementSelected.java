package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementSelected {

	static WebDriver driver;
	public static void main(String[] args) {

		//WebDriver 
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		WebElement checkbox=driver.findElement(By.name("agree"));
		
		checkbox.click();
		
		
		boolean b=checkbox.isSelected();
		System.out.println(b);// true
		
		// let create a genric method similar to displayed and enabled to handle the execption
		
		
		By CheckboxElement=By.name("agree11");// here i am pass wrong value to check the generic method
		
		boolean b2=isElementSelected(CheckboxElement);
		System.out.println(b2);
	}

	// add this method to Element util
	
	public static boolean isElementSelected(By Locators)
	{
		try {
			return getElement(Locators).isSelected();
			
		} catch (NoSuchElementException e) {
			System.out.println("Please pass the right locator "+Locators);
			return false;
		}
	}
	
	
	
	public static WebElement getElement(By Locators)
	{
		return driver.findElement(Locators);
	}
}
