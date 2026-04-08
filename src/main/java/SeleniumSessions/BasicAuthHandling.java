package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicAuthHandling {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		
		/*
		 * for basic auth we need to send the user name and password in the url only
		 * 
		 * that is after https:// we need to provide user name and password sperated by :
		 * then after password add @ to domin url
		 */

		
	}

}
