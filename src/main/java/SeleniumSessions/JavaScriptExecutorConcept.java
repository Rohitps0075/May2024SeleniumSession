package SeleniumSessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorConcept {

	
	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {


		/*
		 * we know that we have done the top casting that WebDriver driver = new ChromeDriver();
		 * WebDriver is interface and we can access all the methods to remote drivers from remote to chrome driver but we can't access the methods of
		 * java script executor because there will fail of reference type check
		 * so here we have to do interface casting to access all the methods of java script executor.
		 * 
		 * javaScriptExecutor js=(javaScriptExecutor) driver;
		 * 
		 * with the help of js we can access executeScript method
		 * 
		 * and one more thing by doing interface casting there will be no effect on my driver, my driver still pointing to the browser object.
		 */
		
		// get title using javascript executor.
		
		driver=new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		Thread.sleep(3000);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
//		
//		String title=js.executeScript("return document.title").toString();
//		System.out.println(title);
//		/*here i used return , this return is coming from java script and i have used to sting () because the o/p will be in java script string and i am 
//		 * converting it to java string.
//		 */
//		
//		//get page URL using java script executor.
//		
//		String URL=js.executeScript("return document.URL").toString();
//		System.out.println(URL);
//		
//		// execution using generic methods
		
//		System.out.println(getPageTile());
//		System.out.println(getPageURL());
		
		// execution using java script util
		
		javaScriptUtil jutil=new javaScriptUtil(driver);
		System.out.println(jutil.getPageTitle());
		System.out.println(jutil.getPageURL());	
	
	
		// to print alert message
		//js.executeScript("alert('Hi Rohit')");
		
		jutil.getAlert("Java Selenium");
		
		
	
		//driver.quit();
/*
 * interview Q
 * how to fetch title and url of the page without using getTitle and getCurrentURL method
 * ans: by using java script executor
 * document.title and document.URL
 */
	}

	// generic methods
	public static String getPageTile()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		String title=js.executeScript("return document.title").toString();
		return title;
	}
	public static String getPageURL()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		String URL=js.executeScript("return document.URL").toString();
		return URL;
	}
	
	
}
