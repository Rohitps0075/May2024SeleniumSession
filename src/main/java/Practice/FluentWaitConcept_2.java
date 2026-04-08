package Practice;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitConcept_2 {

	public static void main(String[] args) {

		/*
		 * wait is a interface which as until absract method
		 * 
		 * flunet wait is class which as until methods(override) and indivuasal methods , in how fluent class implements the wait inteface
		 * 
		 * webdriver wait is class which extends the fluent class and also does not have any method.
		 */
	
	
		WebDriver driver=new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		
		Wait<WebDriver> wait=new FluentWait<WebDriver>(driver)
								.withTimeout(Duration.ofSeconds(10))
									.pollingEvery(Duration.ofSeconds(2))
										.ignoring(NoSuchElementException.class)// this will wait until 10 sec to complete or it will ignore the exception untill time completes
											.withMessage("== element is not found==");
		
		// here webdriver is a input type and driver means on which entity we are applying the fluent wait.
		
		
		//why webdriver wait is given with no methods and we can directly use fluent wait.?
		// here we are creating the object at the lowest level
		//exdening all the fluent class methods so tomorrow if i want to creat a custom wait then i can access or extend the fluent class features.
		
		
		// what is the diffrence between fluent wait and webdriver wait
		// there is no diffrence between fluent and webdriver wait in how webdriver wait is child of fluent wait and inherting all the methods of fluent wait
		// the fluent wait have some indivuals methods like withTimeouts, pollingEvery,ignoring,withMessage()
		
		
		
		
	
	
	
	
	
	
	
	
	}

}
