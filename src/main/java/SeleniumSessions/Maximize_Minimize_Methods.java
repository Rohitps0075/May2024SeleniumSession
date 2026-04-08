package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Maximize_Minimize_Methods {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		//driver.manage().window().fullscreen();  for big screens
		driver.manage().window().minimize();
		driver.get("https://www.google.com");
		
		driver.manage().window().maximize();//--->//since we have minimized the browser againg we have to max
		
		
		driver.quit();
		
	}

}
