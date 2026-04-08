package SeleniumSessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSPopUp {

	public static void main(String[] args) throws InterruptedException {
		/*
		 * there are 3 types of js pop ups
		 * 1. alert pop up--will have only ok button
		 * 2 confirm popup-- will have ok and cancel button
		 * 3 prompt popups-- for this we need to end the value in field provided and click on ok or cancel button
		 * 
		 * these pop up are not webelement and we can't inspect them
		 */
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		// 1 alert pop up
//		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
//		// once we click on the button the driver control will still on the main page we need to switch the contro; from page to pop up
//		
//		Alert alert=driver.switchTo().alert();
//		
//		Thread.sleep(3000);
//		String text=alert.getText();
//		System.out.println(text);
//		//alert.accept();// will clcik on the ok buttom
//		
//		alert.dismiss();// this will cancel the alert;
		
		//2 confirm pop up
		
//		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
//		
//		Alert alert=driver.switchTo().alert();
//		
//		String text=	alert.getText();
//		System.out.println(text);
//		
//	//	alert.accept();
//		
//		alert.dismiss();
		
		// 3 prompt pop up
		
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		
		Alert alert=driver.switchTo().alert();
		
		String text=alert.getText();
		System.out.println(text);
		
		alert.sendKeys("Rohit shepur");
		
		alert.accept();
		
		//alert.dismiss();
	}

}
