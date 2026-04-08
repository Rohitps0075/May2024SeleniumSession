package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptUse {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.navigate().to("https://selectorshub.com/xpath-practice-page/");
		
		//get title
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
//		String title=js.executeScript("return document.title").toString();
//
//		String url=js.executeScript("return document.URL").toString();
//		
//		System.out.println(title+"==="+url);
//		
//		// get all the text of the page
//		
//	System.out.println(js.executeScript("return document.documentElement.innerText").toString());
//	
//	driver.get("https://www.google.com");
//	
//	js.executeScript("history.go(-1)");
//	
//	js.executeScript("history.go(1)");
//	
//	js.executeScript("history.go(0)");
//	
//	js.executeScript("alert('Hi Rohit')");
	
	// scroll down
	
	js.executeScript("window.scrollTo(0,800)");
	
	// to bottom
	js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

	Thread.sleep(2000);
	js.executeScript("window.scrollTo(document.body.scrollHeight,0)");
	Thread.sleep(2000);
	js.executeScript("window.scrollTo(0,document.body.scrollHeight/2)");
	Thread.sleep(2000);
	
	// scroll to particual element
	
	js.executeScript("arguments[0].scrollIntoView(true)",driver.findElement(By.xpath("//span[text()='Get In Touch']")));
	
	js.executeScript("arguments[0].style.border='3px solid green'", driver.findElement(By.xpath("//span[text()='Get In Touch']")));
	
	}

}
