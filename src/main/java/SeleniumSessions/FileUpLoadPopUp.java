package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpLoadPopUp {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");
		
		WebElement fileUpLoad=driver.findElement(By.id("file-upload"));
		
		fileUpLoad.sendKeys("C:/Users/ShepurRo/Downloads/Screenshot .jpg");
		
		/*
		 * for file upload pop we need to use sendkeys method and provide the path of the file along with file name
		 * 
		 * and make sure the choose file  should have the type=file then only this will work otherwise we can't automate
		 * 
		 */
	}

}
