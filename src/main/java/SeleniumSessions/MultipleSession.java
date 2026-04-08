package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class MultipleSession {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();// SID is 123
		driver=new ChromeDriver();// SID is 456
		driver=new ChromeDriver();// SID is 789
		
		driver=new EdgeDriver(); // // SID is 367
		
		/*
		 * the moment we launch browser new session id will be created.
		 * 
		 */
		
		
		
		driver.quit();// edge browser will be closed.
		
		driver.close();// no sush session exception --> session id is null,,, because agter quit() session id will be set to null.
		
		
		
	}

}
