package Practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class popUPHandleing {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,300)");
		
		// alert pop 
		driver.findElement(By.id("alertBtn")).click();
		Thread.sleep(1000);
		Alert alert=driver.switchTo().alert();
		
		alert.accept();
		//alert.dismiss();
		
		//  confirmation pop up
		driver.findElement(By.id("confirmBtn")).click();
		Thread.sleep(1000);
		Alert alert1=driver.switchTo().alert();
		//alert1.accept();
		alert1.dismiss();
		
		// prompt pop up
		
		driver.findElement(By.id("promptBtn")).click();
		Alert alert2=driver.switchTo().alert();
		alert2.sendKeys("Rohit Shepur Rohit Shepur");
		alert2.accept();
		
		
		

	}

}
