package SeleniumSessions;

import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicAuthUsingHasautheciater {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		String userName="admin";
		String passWord="admin";
		
		
		
		HasAuthentication hs=(HasAuthentication)driver;
		hs.register(()-> new UsernameAndPassword(userName, passWord));
		
		driver.get("https://the-internet.herokuapp.com/basic_auth");
		
		
		
		
		
		((HasAuthentication)driver).register(()->new UsernameAndPassword(userName,passWord));
		
		
		
		driver.navigate().to("https://practice.expandtesting.com/basic-auth");
		
		
		
		
		
	}

}
