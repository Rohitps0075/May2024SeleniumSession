package SeleniumSessions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForElements {
	static WebDriver driver;
	public static void main(String[] args) {


		 driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By allFooterLinks=	By.cssSelector("footer a");
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		List<WebElement> footerlist=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allFooterLinks));
		
		int count=footerlist.size();
		System.out.println(count);
		
		// using Visiblity genaric method
		
		List<WebElement> footerlist_g=waitforElementVisiblity(allFooterLinks, 10);
		int count_g=footerlist_g.size();
		System.out.println(count_g+"  using Visiblity genaric method");
		
		
		// using Presence generic method
		List<WebElement> list_P=waitforElementsPresence(allFooterLinks, 10);
		int count_p=list_P.size();
		System.out.println(count_p+"  using Presence genaric method");
	}

	
	// gerneric method for visibilityofAllElementLocatedBy
	
	public static List<WebElement> waitforElementVisiblity(By Locator,int timeout)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(Locator));
	}
	
	// similarlery for we have another method 
	public static List<WebElement> waitforElementsPresence(By Locator,int timeout)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(Locator));
	}
	
	/* Q1 what is the diffrence between visibilityofAllElementsLocatedBy and presenceofAllElementLocatedBy method
	 * 
	 * the visiblity method will check all the element are present on the page or not
	 * 
	 * presence method will check if atleast one of the element is present on the page or not.
	 * 
	 * so we always go with visibility of method.
	 * 
	 * Q2 what are the diffrenet ways of getting webelements
	 * 1 using fined element 
	 * 2 using waits i.e. visibility of all elements located by
	 * 
	 */
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
