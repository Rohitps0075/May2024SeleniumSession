package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownAllOptions {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://orangehrm.com/en/30-day-free-trial");
		
		By dropDownList=By.xpath("//select[@id='Form_getForm_Country']/option");
		
		
		WebElement ele=driver.findElement(dropDownList);
		
	Select select= new Select(driver.findElement(dropDownList));
		
	List<WebElement> list=	select.getOptions();
		
	for(WebElement e: list)
	{
		String text=e.getText();
		System.out.println(text);
	}
		
		
	}

}
