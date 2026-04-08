package Practice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getFullTextofPage_JS {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		String text=js.executeScript("return document.documentElement.innerText").toString();
System.out.println(text);

js.executeScript("alert('Hi Rohit')");
		
	}

}
