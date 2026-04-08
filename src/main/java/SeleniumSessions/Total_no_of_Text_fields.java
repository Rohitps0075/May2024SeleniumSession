package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Total_no_of_Text_fields {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		List<WebElement> textFields=driver.findElements(By.className("form-control"));
		
		int totaltextfields=textFields.size();

		System.out.println(totaltextfields);
		
		
		
		for(WebElement e: textFields)
		{
			String Placholder_text=e.getAttribute("placeholder");
			System.out.println(Placholder_text);
		}
		
		
	}

}
