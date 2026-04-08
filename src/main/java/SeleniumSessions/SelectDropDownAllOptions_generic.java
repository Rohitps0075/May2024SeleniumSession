package SeleniumSessions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownAllOptions_generic {

	static WebDriver driver;
	public static void main(String[] args) {

		driver=new ChromeDriver();

		driver.get("https://orangehrm.com/en/30-day-free-trial");

		
	By Country=	By.id("Form_getForm_Country");
	
		// to validate single option
	if(getDropdownOptionTextList(Country).contains("India"))
			{
		System.out.println("Pass");
			}
	
	// to validate multiple option
	
	List<String> values=Arrays.asList("India", "Angola","Hong Kong");
	
	if(getDropdownOptionTextList(Country).containsAll(values))
	{
		System.out.println("Pass");
	}
	
	
	
	}

	
	public static WebElement getElement(By Locators)
	{
		return driver.findElement(Locators);
	}
	
	public static List<String> getDropdownOptionTextList(By Locators)
	{
		Select select = new Select(getElement(Locators));
		
		List<WebElement> optList=select.getOptions();
		
		List<String> list=new ArrayList<String>();
	System.out.println(optList.size());
	
	for(WebElement e: optList )
	{
		String text=e.getText();
		list.add(text);
		
	}
		return list;
		
		
	}
	
	
}
