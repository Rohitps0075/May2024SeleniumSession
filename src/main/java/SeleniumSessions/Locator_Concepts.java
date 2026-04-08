package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator_Concepts {

	public static void main(String[] args) {

		/*Lacator: there are 8 types and all are belong to By class
		 * ID, name, classname, xpath, css selector, link text, partial link text, tag name
		 * 
		 * 
		 */
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		//ID, it is an attribute, and id will be unique
//		driver.findElement(By.id("input-firstname")).sendKeys("Rohit");
//		driver.findElement(By.id("input-lastname")).sendKeys("Shepur");
//		System.out.println("details entered");
		
		
		//name. it ia attrubute, name can also be duplicate.
		
//		driver.findElement(By.name("firstname")).sendKeys("Rohit");
//		driver.findElement(By.name("lastname")).sendKeys("Ps");
//		System.out.println("details entered");
	
		//class name it is attribute and class name can also be duplicate.
		
//		driver.findElement(By.className("form-control")).sendKeys("Rohit");
//		//driver.findElement(By.className("form-control")).sendKeys("");
//		System.out.println("details entered");

		//xpath not an attribute, it is the address of the element in DOM
		
//		driver.findElement(By.xpath("//*[@id=\"input-firstname\"]")).sendKeys("shepur");
//		driver.findElement(By.xpath("//*[@id=\"input-lastname\"]")).sendKeys("shepur");
//		System.out.println("detils entered");

		//css selector not an attribute.
		
//		driver.findElement(By.cssSelector("#input-firstname")).sendKeys("PERWEYWT");
//		driver.findElement(By.cssSelector("#input-lastname")).sendKeys("WTWERTHRT");
//		
//		System.out.println("detils entered");
		
		
		// link text, this is only for links and tag is <a>
		
		//driver.findElement(By.linkText("Login")).click();
		
		// partical link text, it is only for link we can use this when the name is too big
		
		
//		driver.findElement(By.partialLinkText(" payments")).click();
//		
//		System.out.println("iteam got clicked");
		

		// tagname
		String header_name=driver.findElement(By.tagName("h1")).getText();
		
		System.out.println(header_name);
		
		
		
		driver.quit();
		
		
		

	}

}
