package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickActions {

	static WebDriver driver;
	public static void main(String[] args) {
		 driver=new ChromeDriver();
		 //example 1
//		driver.get("https://the-internet.herokuapp.com/context_menu");
//		Actions act=new Actions(driver);
//		act.contextClick(driver.findElement(By.id("hot-spot"))).perform();
		 
		 //example 2

		 driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		 Actions act=new Actions(driver);
		 
//		 act.contextClick(driver.findElement(By.xpath("//span[text()='right click me']"))).perform();
//		 
//		 List<WebElement> list=driver.findElements(By.cssSelector("ul.context-menu-list span"));
//		 System.out.println(list.size());
//		 
//		 for(WebElement e:list)
//		 {
//			String text= e.getText();
//		 System.out.println(text);
//		 
//		 if(text.equals("Copy"))
//		 {
//			 e.click();
//			 break;
//		 }
//		 
//		 
//		 }
		 
		 doRightClick(By.xpath("//span[text()='right click me']"), By.xpath("//span[text()='Quit']"));
		 
	}

	public static void doRightClick(By Locators, By Locator_2)
	{
		Actions act=new Actions(driver);
		act.contextClick(driver.findElement(Locators)).perform();
		act.click(driver.findElement(Locator_2)).perform();
	}
}
