package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BigBasketMultiMenuHandling {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {

		driver=new ChromeDriver();
		
		driver.get("https://www.bigbasket.com/");
		
		By Level_1_Menu=By.xpath("(//span[text()='Shop by'])[2]");
		By Level_2_Menu=By.linkText("Beverages");
		By Level_3_Menu=By.linkText("Tea");
		By Level_4_Menu=By.linkText("Tea Bags");
//		By Level_2_Menu=By.linkText("Eggs, Meat & Fish");
//		By Level_3_Menu=By.linkText("Poultry");
//		By Level_4_Menu=By.linkText("Turkey");
		
		
		parentChildMenu(Level_1_Menu, Level_2_Menu, Level_3_Menu, Level_4_Menu);

	}


	//add the below method to element util
	
	public static void parentChildMenu(By Level_1_Menu, By Level_2_Menu, By Level_3_Menu, By Level_4_Menu) throws InterruptedException
	{
		getElement(Level_1_Menu).click();
		Thread.sleep(4000);
		Actions act=new Actions(driver);
		
		act.moveToElement(getElement(Level_2_Menu)).perform();
		Thread.sleep(4000);
		
		act.moveToElement(getElement(Level_3_Menu)).perform();
		Thread.sleep(4000);
		getElement(Level_4_Menu).click();
	}
	
	public static WebElement getElement(By Locators)
	{
		return driver.findElement(Locators);
	}
	
	
	
	
	
}
