package Practice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class javaScriptConcept {
	static WebDriver driver;
	public static void main(String[] args) {

		 driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		String title=js.executeScript("return document.title").toString();
		
		System.out.println(title);
		
		String url=js.executeScript("return document.URL").toString();
		System.out.println(url);
		
		
	System.out.println(	getPageTitleWithJS());
		System.out.println(getPageURLWithJS());
		
	}
	public static String getPageTitleWithJS()
	{
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		String title=js.executeScript("return document.title").toString();
		return title;
		
	}
	
	public static  String getPageURLWithJS()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
	String url	=js.executeScript("return document.URL").toString();
		return url;
	}
	
}
