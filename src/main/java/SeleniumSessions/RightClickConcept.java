package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickConcept {
	static WebDriver driver;

	public static void main(String[] args) {


		driver=new ChromeDriver();
		
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		
	By rightClickMe=	By.xpath("//span[text()='right click me']");
	
//	Actions act=new Actions(driver);
//	
//	act.contextClick(driver.findElement(rightClickMe)).perform();
//	
//	List<WebElement> optionList=driver.findElements(By.cssSelector("ul.context-menu-root span"));
//	
//	System.out.println(optionList.size());
//	
//	for(WebElement e: optionList)
//	{
//		String text=e.getText();
//		System.out.println(text);
//		
//		if(text.contains("Paste"))
//		{
//			e.click();
//			break;
//		}
//	}
	
	// using below generic method
	
	By LocatorClick=By.xpath("//span[text()='Delete']");
	
	doRightClick(rightClickMe, LocatorClick);
	
	
	}
	
	public static void doRightClick(By Locators, By LocatorClick)
	{
		Actions act=new Actions(driver);
		
		act.contextClick(driver.findElement(Locators)).perform();
		
		getElement(LocatorClick).click();
	}
	
	public static WebElement getElement(By Locators)
	{
		return driver.findElement(Locators);
	}

}
