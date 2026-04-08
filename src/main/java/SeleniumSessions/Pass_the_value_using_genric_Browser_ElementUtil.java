package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Pass_the_value_using_genric_Browser_ElementUtil {

	public static void main(String[] args) throws InterruptedException {

		BrowserUtil butil=new BrowserUtil();
		WebDriver driver=butil.initilizeBrowser("chrome");
		//driver.manage().window().maximize();
		butil.luanchURL("www.google.com/");
		
		System.out.println(butil.getPageTitle());
		
		By emailid=By.id("input-email");
		By password=By.id("input-password");
		
		
		Elementutil eutil=new Elementutil(driver);
		
		eutil.dosendKeys(emailid, "Hello i'm the username");
		eutil.dosendKeys(password, "i'm the password");
		
		Thread.sleep(2500);
		
		System.out.println("username entered");
		System.out.println("Password entered");
		
		butil.quitBrowser();
		
		
		
		
		
		
	}

}
