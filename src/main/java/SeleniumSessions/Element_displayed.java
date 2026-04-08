package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Element_displayed {

	
	static WebDriver driver;
	
	public static void main(String[] args) {
		// is displayed method is used to check wheather the element is present in the page or not.
		
		
		
		//WebDriver 
		driver=new ChromeDriver();
		
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		WebElement ele=driver.findElement(By.id("input-email"));
		
		
		boolean b=ele.isDisplayed();
		
		System.out.println(b);
		
		
		/* what is the main problem with is displayed method
		 * 
		 * see below example
		 */
		
		//driver.findElement(By.id("input-password11")).isDisplayed(); // actual value: input-password, but here i am writing incorrect value so explain the problem
		
		/*
		 * is displayed method will return true or false but in the above example line 33 
		 * we have written incorrect locator value after that is displayed is there
		 * when we run the program we will get no such element execption (Unable to locate element)because of inorrect value that we are passing, but is displayed is not printing any
		 * false value which looks ugle
		 * 
		 */

		// Commenting line 33 so see the solution.
		
		// so here we have created a genaric method where we writen the is displayed method inside the try block and handling it in catch block
		// if we right locator then we will true value if we pass worng valuie then we get fasle value run by sending the wrong value.
		// so the 
		
		By Password=By.id("input-password11");
		
		boolean b2=isElementDisplayed(Password);
		System.out.println(b2);
		
		// so now we will not get any exception because it will be handeled by try and catch blocks
		
		
		
		
	}
	// Commenting line 33 so see the solution.
	// add this to Element util
	public static boolean isElementDisplayed(By Locators)
	{
		try {
			return getElement(Locators).isDisplayed();
		} 
		
		catch (NoSuchElementException e) {
			System.out.println("Element is not displayed" + Locators);
			return false;
		}
		
	}
	
	public static WebElement getElement(By Locators)// make webdriver globel variable and make it static 
	{
		return driver.findElement(Locators);
	}

}
