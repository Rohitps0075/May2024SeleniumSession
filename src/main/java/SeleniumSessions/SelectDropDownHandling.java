package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownHandling {

	/*
	 * select based drop downs means the drop down will have html tag as select
	 * 
	 * we need to create the object of select class and pass the webelement
	 * 
	 * 
	 */
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		
		driver.get("https://orangehrm.com/en/30-day-free-trial");
		
		By country=By.id("Form_getForm_Country");
	
	
		WebElement ele=driver.findElement(country);
		
		Select select=new Select(ele);
		
		// this will select the option based on the drop down options avilable in the DD we need to send exact text because java is case sencitive 
		select.selectByVisibleText("India");
		
		// this will select based on the index , for example we have provide as 10 so at 10th index what ever  option is present that will be selected
		select.selectByIndex(10);
		
		// this will select based on the value we provide means in in the dom every option will have a value= someting we are passing that somting here.
		select.selectByValue("Cayman Islands");

		
		
		int count=select.getOptions().size();
		System.out.println(count); //o/p 233 options avilable in the drop down
		
	}
	
	
}
