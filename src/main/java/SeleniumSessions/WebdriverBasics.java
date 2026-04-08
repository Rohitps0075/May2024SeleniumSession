package SeleniumSessions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

/*
 * Selenium 
 * 
 * Advantages
 * 
 * 1 Selenium is free and open source means source code is avilable
 * 2 selenium supports all browser
 * 3 slenium is platform independent i.e. windows, mac, lunix, will not support uniex
 * 4 selenium supports all lang
 * 5 selenium is the only one which follows W3Cwebderiver protocol
 * 
 * 
 * disadvantages
 * 
 * does not support mobile testing, performace testing, API testing
 * we can't automate captch and recaptcha
 * we cant't automate otp's, bar code and qr code
 * we cant automate pdf, word doc, text file, for this we need 3 party api's
 * test reporting need to use 3 party tools.
 * 
 * 
 * as of now we wirte the scripts in src/main/java
 * once we implement testng the we will write our in src/test/java.
 */

public class WebdriverBasics {

	public static void main(String[] args) {

		//EdgeDriver driver=new EdgeDriver();
		ChromeDriver driver=new ChromeDriver();// will launch the browser
		
		driver.get("https://www.google.com");// this method will enter the url
		// it's mandatory to write https protocol
		
		String title=driver.getTitle();// this method will fetch the title of the page
		System.out.println(title);
		
		if( title.equals("Google"))
		{
			System.out.println("correct title--pass");
			
		}
		else
		{
			System.out.println("in correct title -- fail");
		}
				
		driver.quit();
	}

}
