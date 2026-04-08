package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownHandling_with_Generics {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {


		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		
		By dropDown=By.id("drop1");
		
		
		selectDropdownbyVisiableText(dropDown, "doc 3");
		
		Thread.sleep(3000);
		
		selectDropdownbyIndex(dropDown, 0);
		Thread.sleep(3000);
		selectDropdownbyValue(dropDown, "ghi");
		
		
		int count=selectDropdoewOptionCount(dropDown);
		System.out.println(count);
		
		driver.quit();
	}

	/**
	 * the below method is already present in element util
	 * @param Locators
	 * @return
	 */
	
	public static WebElement getElement(By Locators)
	{
		return driver.findElement(Locators);
	}
	
	/**
	 * 
	 * @param Locators
	 * @param visiableText
	 * 
	 * this method will select the drop down option based on visiable text
	 */
	public static void selectDropdownbyVisiableText(By Locators, String visiableText)
	{
		Select select=new Select(getElement(Locators));
		select.selectByVisibleText(visiableText);
	}
	
	/**
	 * 
	 * @param Locators
	 * @param index
	 * 
	 * this method will select the drop down option based on index value
	 */
	
	public static void selectDropdownbyIndex(By Locators, int index)
	{
		Select select=new Select(getElement(Locators));
		select.selectByIndex(index);
				
	}
	/**
	 * 
	 * @param Locators
	 * @param value
	 * 
	 * this method will slect the drop down option based on value attribute value.
	 */
	public static void selectDropdownbyValue(By Locators, String value) {
		Select select=new Select(getElement(Locators));
		select.selectByValue(value);
	}
	
	/**
	 * 
	 * @param Locators
	 * @return
	 * 
	 * this method will return the no of options avilable in the drop down
	 */
	
	public static int selectDropdoewOptionCount(By Locators)
	{
		Select select=new Select(getElement(Locators));
		return select.getOptions().size();
	}
	
	
	
	
	
	
}
