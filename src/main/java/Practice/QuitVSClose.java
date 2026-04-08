package Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class QuitVSClose {
	
	
	
	public static void main(String[] args) {
		
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https:\\www.google.com");
		
		String title=driver.getTitle();
		System.out.println(title);
		
		
		driver.quit();
		//driver.close();
		System.out.println(driver.getTitle());
	}

}
