package Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindowConcept {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/en/30-day-free-trial");
		String parentID=driver.getWindowHandle();
		
//		driver.switchTo().newWindow(WindowType.TAB);
//		// this will open a new tab and also the driver will also switch
//		
//		driver.get("https://www.google.com");
//		driver.close();
//		// this will clsoe the tab and driver will not switch to parent so we need to switch the driver from child to parent
//		
//		driver.switchTo().window(parentID);
//		
//		System.out.println(driver.getTitle());
		
		
		
		// another way
		
		driver.switchTo().newWindow(WindowType.WINDOW).switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://www.google.com");
//		
//		System.out.println(driver.getTitle());
//		
//		driver.close();
//		
//		driver.switchTo().window(parentID);
//		
//		System.out.println(driver.getTitle());
		
		
		
		

		
	}

}
