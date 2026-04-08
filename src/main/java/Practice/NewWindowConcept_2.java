package Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindowConcept_2 {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
	String parentID=driver.getWindowHandle();
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.navigate().to("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		String windowID=driver.getWindowHandle();
		System.out.println(driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.navigate().to("https://omayo.blogspot.com/");
		System.out.println(driver.getTitle());
		driver.close();
		
		driver.switchTo().window(windowID);
		System.out.println(driver.getTitle());
		
		driver.close();
		
		driver.switchTo().window(parentID);
		System.out.println(driver.getTitle());
		
		
		
		
		
		
		
		
		
	}

}
