package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownHandleWithoutSelectClas_Genaric {

	static WebDriver driver;
	public static void main(String[] args) {

		driver=new ChromeDriver();
		
		driver.get("https://orangehrm.com/en/30-day-free-trial");
		
		
		By country=By.xpath("//select[@id='Form_getForm_Country']/option");
	
		By country_1=By.xpath("//select[@id='Form_getForm_Country']");
	
		//slectDropdownValue(country, "Guyana");
		selectDropDownvalueUsingSlect(country_1, "Germany");
	

		driver.quit();
	}

	public static List<WebElement> getElements(By Locators)
	{
		return driver.findElements(Locators);
	}
	
	//add to element util
	public static void slectDropdownValue(By Locators, String value)
	{
		List<WebElement> list=getElements(Locators);
		
		selectDropDown(list, value);/////replacing the below code with is generic
//		int count=list.size();
//	System.out.println(count);
//	
//	for(WebElement e: list)
//	{
//		String text=e.getText();
//		System.out.println(text);
//		
//		if(text.contains(value))
//		{
//			e.click();
//			break;
//		}
//	}
	}
	public static WebElement getElement(By Locators)
	{
		return driver.findElement(Locators);
	}
	// in similar way i can create a generic methid for slect class also like above from line 34 to 52
	
	public static void selectDropDownvalueUsingSlect(By Locators, String value)
	{
		Select select=new Select(getElement(Locators));
		
		List<WebElement>list=select.getOptions();
		selectDropDown(list, value);/////replacing the below code with is generic
		
//		System.out.println(list.size());
//		for(WebElement e:list) {
//			String text=e.getText();
//			System.out.println(text);
//			if(text.contains(value))
//			{
//				e.click();
//				break;
//			}
//
//		}
		
	}
	
	// if u see the code in both methods are same i.e is from 38 and 65 so lets create a generic method for that
	
	private static void selectDropDown(List<WebElement> list, String value)
	{
		System.out.println(list.size());
		for(WebElement e:list) {
			String text=e.getText();
			System.out.println(text);
			if(text.contains(value))
			{
				e.click();
				break;
			}

		}
	}
	
	// generic method for select class object
	public Select getSelect(By Locators)
	{
		return new Select(getElement(Locators));
	}
	
	
	
}
