package Practice;

import org.openqa.selenium.HasAuthentication;import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicauthPOPUP {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		// way 1 of handling basic auth that we are passing the credtianls in the url onl
		
		//driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		
		//way 2 using HasAuthenatication
		
//		HasAuthentication has=(HasAuthentication)driver;
//		
//		String username="admin";
//		String Password="admin";
//		has.register(()-> new UsernameAndPassword(username,Password));
//		driver.get("https://the-internet.herokuapp.com/basic_auth");
		
		
		
		HasAuthentication has=(HasAuthentication)driver;
		has.register(()-> new UsernameAndPassword("admin", "admin"));
		
		driver.get("https://the-internet.herokuapp.com/basic_auth");
		
		
		
		
		
		
	}

}
