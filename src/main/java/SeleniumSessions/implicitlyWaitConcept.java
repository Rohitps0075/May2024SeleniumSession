package SeleniumSessions;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class implicitlyWaitConcept {
	/*
	 * let's begin with an example
	 * i launch an application and in the application some element may take some time to load or visable on the page
	 * if the element is not found then we will get no such element exception, because there is some synce issue with the script and the browser
	 * we nee to handle this using some wait.
	 * 
	 * there are 2 type of wait
	 * 1 static wait 
	 * 2 explict wait
	 * 		2.1 fluent wait
	 * 		2.2 webdriver wait.
	 * 
	 * 1. static wait: Thread.sleep(timeouts)--> this is an example for static wait
	 * where Thread is class and sleep() is method, here we are providing some wait time.
	 * the proble with Thread.sleep is for ex i have taken Thread.sleep(10000)//10 sec has a wait time to find an element or to load an element
	 * if the element is found within 2sec, then T.sleep will wait untill the 10sec is over, here we are wasting 8sec of time even thoug the element found with in2 sec
	 * if element not found after 10 sec the will throw no such element exception
	 *
	 *so to handle this we need to go for waits
	 *in waits if the given time is 10sec and the element found within 2 sec then 8sec will be cancled and there is no waste of time.
	 *lets see diffrenent type of waits
	 *
	 *
	 *1. implicitly wait
	 *see below example/program. 
	 */

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);// this is depracted
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("input-email")).sendKeys("Rohit@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("qwerty");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		
		/*in the above code we have used implicitly wait---> this is global wait means the wait will be applied for all the elements
		 * i.e. for email element will wait for 10sec same for password and login which is one of the drawback
		 * 
		 * issue 2: i will comment wait and will write wrong id for email --once i run the script immediatly i will get no such element exception
		 * now i uncomment the wait and keep wrong id has it is, --once i run the script , the script will wait 
		 * till 10sec to over after that i will get no such element exception
		 * 
		 * issue 3 : unnessarly the wait is applied on the other element also.
		 * 
		 * issue 4 : we can't appliy wait for specif element
		 * 
		 * issue. 5 we can't apply wait for non webelement like gettitle , get url etc
		 *
		 *to over come this issue we can go with explict wait
		 * 
		 */
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
