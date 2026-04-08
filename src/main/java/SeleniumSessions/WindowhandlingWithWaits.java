package SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowhandlingWithWaits {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/windows");
		driver.findElement(By.xpath("//a[text()='Click Here']")).click();

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		boolean flag = wait.until(ExpectedConditions.numberOfWindowsToBe(2));
//		System.out.println(flag);

		boolean flag = waitforNewWindoworTab(5, 2);
		System.out.println(flag);

	}

	public static boolean waitforNewWindoworTab(int timeouts, int expectedWindows) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		try {
			return wait.until(ExpectedConditions.numberOfWindowsToBe(expectedWindows));
		} catch (TimeoutException e) {
			System.out.println("expected windows are not matching " + expectedWindows);
		}
		return false;
	}

	/*
	 * implicitly wait is a global wait which is appliced for all the elements
	 * driver.mange().timeouts().implicitywait(Duration.ofSeconds(10));
	 * 
	 * problems with IW
	 * 
	 * it is global wait it is applied for all other waits if we pass the wrong
	 * xpath the iw will untill the time is completed and then it will trow the
	 * timeout exception we can't apply wait on specifc element we can't wait for
	 * non weblement like title url ***************************************** so far
	 * covered topics in explicit waits
	 * 
	 * waits is an interface which as 1 abstarct methods until which is implementd
	 * bt fluent wait which is aclass and this methods overrides the until methods
	 * and as indivisual methods the fluent class is extended by webdriver wait
	 * class and which does not have a methods
	 * 
	 * explicit wait--- fluent wait and webdriver wait
	 * 
	 * methods used so far
	 * 
	 * presence of element located()---> this method will check the element in the dom but doest care about the element is in web page or not
	 * 
	 * visibility of element located()---> this method will check the element present in the dom and visible on the webpage
	 * visibale menets the height and width of the element should be >0
	 * 
	 * these elemenet will return webelement
	 * 
	 * by using this we can do click and sendkeys actions
	 * 
	 * elementtobeclickable()--> the method will check for the element to be visiable and do the click action
	 * 
	 * pressence of all element locatedBy()---> will return list of webelements and this method will check at least one element should be present on the webpage
	 * 
	 * visibility of all element located by()---> this methods will wait for all the element to be present on the webpage.
	 * 
	 * titleis("expected title")---> boolean value use try catch block
	 * 
	 * titleconatis(expected title)=-- boolean value use try catch block
	 * 
	 * alert is present()---> will return Alert class so we can access all the alert methods, by using the alert the switch will done no need to use seperate swtuch 
	 * 
	 * frame is to be avaliable and switch to it ---> this method will wait for the frame and will switch to the fram by loctaor name/id index webelement
	 * 
	 * number of windows to be(expected count)---> this will return boolean value so use try cathc block.
	 * 
	 * 
	 * polling period--the time duration between one request to another request is called polling period the default polling period is 500Ms.
	 * 
	 * urlcontains(expected url)---> will return tru or false so handle in try catch block
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 */

}
