package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownHandleWithoutSelectClas {

	public static void main(String[] args) {

		/*
		 * we can handle drop down without select class that is using the find elements method
		 * let see the example below
		 */
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
	
		By Dropdown=By.xpath("//select[@class='combobox']/option");
		
		List<WebElement> optionList=driver.findElements(Dropdown);
		
		System.out.println(optionList.size());
		
		for(WebElement e: optionList) {
			
			String text=e.getText();
		
			System.out.println(text);
			
			if(text.equals("doc 3"))
			{
				e.click();
				break;
			}

		
		
	}
		driver.quit();

}
}
