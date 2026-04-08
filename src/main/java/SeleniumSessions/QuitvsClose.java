package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class QuitvsClose {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com");
		
		System.out.println(driver.getTitle());
		
	//driver.quit();
//		
//		driver.getTitle();// will get no such session exception -- session id is null
//		// because the quit method is executed the session id will set to null so when we try to featch anything after quit we will get no such session exception.
		
		
		
		// let's try with close
		
		driver.close();// will get no such session exception -- session id is invalid or expired
	// because the when the close method is executed the session id will be expired so when we try to featch after close we will get no such session exception.
		
		driver.getTitle();
	
	}

}
