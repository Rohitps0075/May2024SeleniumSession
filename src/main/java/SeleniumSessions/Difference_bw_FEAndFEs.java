package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Difference_bw_FEAndFEs {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
//		driver.findElement(By.linkText("Loginl")).click();
		
		// o/p will be no such element exception
		// for FE when unable to locate the element will return NSE exception
		
		
		List<WebElement> ele=driver.findElements(By.linkText("Loginl"));
		System.out.println(ele.size());
		//o/p will be 0(zero), when FEs not able to locate the element the it will return empty list. will not give any exception.
	}

}
