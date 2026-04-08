package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindowConcept {

	/**
	 * 
	 * @param args
	 * @throws InterruptedException
	 */
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		// i have launched the url
		driver.get("https://testautomationpractice.blogspot.com/");
		String parentID=driver.getWindowHandle();
		
		// now i have to open a new tab or window...see below
		
		driver.switchTo().newWindow(WindowType.TAB);
		// this will open a new TAB and slow the driver will also swicthed to this new Tab;
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		String tabID=driver.getWindowHandle();
		//similarly for window
		driver.switchTo().newWindow(WindowType.WINDOW);
		// this will open a new window.
		
		driver.get("https://www.google.com");// this will be opened in new window
		System.out.println(driver.getTitle());
		driver.close();// window is closed
		
		Thread.sleep(3000);
		
		//switching to tab
		driver.switchTo().window(tabID);
		System.out.println(driver.getTitle());
		driver.close();// tab will be close
		Thread.sleep(3000);
		// Switching to main page
		driver.switchTo().window(parentID);
		System.out.println(driver.getTitle());
		driver.quit();

		
		
	}

}
