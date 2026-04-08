package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class fileuploadPOPUP {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/upload");
		
		driver.findElement(By.xpath("//input[@id='file-upload']")).sendKeys("C:/Users/ShepurRo/Downloads/AutomationPractice.jpg");
		
		
		
		
	}

}
