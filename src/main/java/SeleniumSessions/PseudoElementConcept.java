package SeleniumSessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PseudoElementConcept {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String jspath="return window.getComputedStyle(document.querySelector(\"label[for='input-firstname']\"),'::before').getPropertyValue('content');";
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		String value=js.executeScript(jspath).toString();
		System.out.println(value);
		
		/*
		 * to handle psudeo element we use the css slector and js path
		 * 
		 * we need to write window.getComputedStyle(element, ::before) method to handle this element.
		 * 
		 */
		
		
		
		
		
	}

}
