package Practice;

import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicAuthHandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		// first way to handle the basic auth
		driver.get("https://admin:admin@practice.expandtesting.com/basic-auth");
		
		// second way to handle the basic auth
		String UN="admin";
		String PW="admin";
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		Thread.sleep(2000);
		
		HasAuthentication hs=(HasAuthentication)driver;
		
		hs.register(()->new UsernameAndPassword(UN, PW));
		
		driver.get("https://practice.expandtesting.com/basic-auth");
		
	
	
	
	}

}
