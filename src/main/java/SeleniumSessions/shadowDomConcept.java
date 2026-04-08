package SeleniumSessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class shadowDomConcept {

	public static void main(String[] args) throws InterruptedException {
		
		/*
		 * shodow roots are the special type of webelements which are used to provide the extra security for the web element
		 * 
		 * for shwdow dom element we need to use css along with js path
		 * xpath will not work for shadow dom elements.
		 * 
		 * one thing should be taken in consideration that
		 * shadow-root(open)---if we see this in dom them it can be automate or we can handle
		 * shadow-root(closed---> these elements can't be automated or handle.
		 */

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(2000);
		String jsPath="return document.querySelector('#userName').shadowRoot.querySelector('#app2').shadowRoot.querySelector('#pizza')";
		
		// use java script executor
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		WebElement pizza=(WebElement)js.executeScript(jsPath);
		// execute script returm me html element selenium doesn't understand html element so we need to cast to webelement
		
		pizza.sendKeys("Veg Pizza");
		
		
		
	}

}
